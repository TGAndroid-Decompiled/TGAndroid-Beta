package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.WallpapersListActivity;
public final class iv9 implements RequestDelegate {
    public final byte a;
    public final Object b;

    public iv9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String G;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                nv9 nv9Var = (nv9) obj;
                int i2 = nv9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ah7.s1(i2).k4(groupcall.users, false);
                    ah7.s1(i2).d4(groupcall.chats, false);
                    if (nv9Var.P != null && !nv9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (vh3.n(groupcall.participants.get(i).peer) == nv9Var.b) {
                                    nv9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = nv9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = nv9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = nv9.J(tL_groupCallParticipantVideo);
                            nv9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, nv9Var.Q, vh3.n(nv9Var.y.peer));
                            pl.e3(new zo9(nv9Var, nv9Var.y.video.endpoint, (byte) 12));
                            return;
                        }
                        pl.e3(new hv9(nv9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                pl.e3(new zo9((c7a) obj, tLObject, (byte) 26));
                return;
            case 2:
                pl.e3(new is9((Object) ((ina) obj), tL_error, tLObject, (byte) 21));
                return;
            case 3:
                pl.e3(new kca(tLObject, (bn9) obj, (byte) 29));
                return;
            case 4:
                pl.e3(new p2b((t2b) obj, tLObject, (byte) 1));
                return;
            case 5:
                w5b w5bVar = (w5b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    pj7.a0(w5bVar.i1).l1(new ArrayList(Arrays.asList(w5bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 6:
                pl.e3(new s9b((StickersActivity) obj, (byte) 1));
                return;
            case 7:
                pl.e3(new jya((nab) obj, tL_error, tLObject, (byte) 11));
                return;
            case 8:
                pl.e3(new p2b((zw1) obj, tL_error, (byte) 9));
                return;
            case 9:
                pl.e3(new doa((dfb) obj, (byte) 27));
                return;
            case 10:
                pl.e3(new p2b((lbb) obj, tLObject, (byte) 10));
                return;
            case 11:
                pl.e3(new p2b((mbb) obj, tLObject, (byte) 12));
                return;
            case 12:
                pl.e3(new p2b((wdb) obj, tLObject, (byte) 28));
                return;
            case 13:
                pl.e3(new p2b((meb) obj, tLObject, (byte) 29));
                return;
            case 14:
                a3c a3cVar = (a3c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (a3cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = qf6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = qf6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = qf6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (oe2.n0(chat)) {
                            arrayList.add(qf6.a0("InactiveChatSignature", null, 2131748957, qf6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (oe2.T(chat)) {
                            arrayList.add(qf6.a0("InactiveChannelSignature", null, 2131748958, G));
                        } else {
                            arrayList.add(qf6.a0("InactiveChatSignature", null, 2131748957, qf6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    pl.e3(new tyb(a3cVar, arrayList, tL_messages_inactiveChats, (byte) 2));
                    return;
                }
                return;
            case 15:
                q4c q4cVar = (q4c) obj;
                if (tLObject != null) {
                    q4cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    q4cVar.getClass();
                    return;
                }
            case 16:
                j7c j7cVar = (j7c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ah7.s1(j7cVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        pl.f3(new ieb(j7cVar, updates, (byte) 25), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                pl.e3(new ieb((p9c) obj, tLObject, (byte) 28));
                return;
            case 18:
                acc accVar = (acc) obj;
                accVar.getClass();
                pl.e3(new tyb((byte) 6, accVar, tL_error, tLObject));
                return;
            case 19:
                int i4 = UndoView.j0;
                pl.e3(new cac((UndoView) obj, tLObject, (byte) 6));
                return;
            case 20:
                ygc ygcVar = (ygc) obj;
                ygcVar.getClass();
                pl.e3(new cac(ygcVar, tLObject, (byte) 8));
                return;
            case 21:
                chc chcVar = (chc) obj;
                chcVar.getClass();
                pl.e3(new cac(chcVar, tLObject, (byte) 9));
                return;
            case 22:
                pl.e3(new cac((thc) obj, tLObject, (byte) 10));
                return;
            case 23:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                return;
            case 24:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                return;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                pl.e3(new hqc(wallpapersListActivity, (byte) 24));
                return;
            case 26:
                s2d s2dVar = (s2d) obj;
                if (tLObject != null) {
                    pl.e3(new qzc(s2dVar, tLObject, (byte) 4));
                    return;
                }
                return;
            case 27:
                pl.e3(new qzc((h4d) obj, tLObject, (byte) 9));
                return;
            default:
                pl.e3(new qzc(tLObject, (b7d) obj, (byte) 20));
                return;
        }
    }
}
