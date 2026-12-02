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
                    zg7.s1(i2).i4(groupcall.users, false);
                    zg7.s1(i2).b4(groupcall.chats, false);
                    if (nv9Var.P != null && !nv9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (uh3.n(groupcall.participants.get(i).peer) == nv9Var.b) {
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
                            nativeInstance.addIncomingVideoOutput(2, str, J, nv9Var.Q, uh3.n(nv9Var.y.peer));
                            ol.d3(new ap9(nv9Var, nv9Var.y.video.endpoint, (byte) 12));
                            return;
                        }
                        ol.d3(new hv9(nv9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ol.d3(new ap9((c7a) obj, tLObject, (byte) 26));
                return;
            case 2:
                ol.d3(new is9((Object) ((hna) obj), tL_error, tLObject, (byte) 21));
                return;
            case 3:
                ol.d3(new kca(tLObject, (bn9) obj, (byte) 29));
                return;
            case 4:
                ol.d3(new p2b((t2b) obj, tLObject, (byte) 1));
                return;
            case 5:
                w5b w5bVar = (w5b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    pj7.a0(w5bVar.i1).k1(new ArrayList(Arrays.asList(w5bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 6:
                ol.d3(new s9b((StickersActivity) obj, (byte) 1));
                return;
            case 7:
                ol.d3(new jya((nab) obj, tL_error, tLObject, (byte) 11));
                return;
            case 8:
                ol.d3(new p2b((yw1) obj, tL_error, (byte) 9));
                return;
            case 9:
                ol.d3(new foa((dfb) obj, (byte) 26));
                return;
            case 10:
                ol.d3(new p2b((lbb) obj, tLObject, (byte) 10));
                return;
            case 11:
                ol.d3(new p2b((mbb) obj, tLObject, (byte) 12));
                return;
            case 12:
                ol.d3(new p2b((wdb) obj, tLObject, (byte) 28));
                return;
            case 13:
                ol.d3(new p2b((meb) obj, tLObject, (byte) 29));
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
                            G = pf6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = pf6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = pf6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (ne2.n0(chat)) {
                            arrayList.add(pf6.a0("InactiveChatSignature", null, 2131748957, pf6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (ne2.T(chat)) {
                            arrayList.add(pf6.a0("InactiveChannelSignature", null, 2131748958, G));
                        } else {
                            arrayList.add(pf6.a0("InactiveChatSignature", null, 2131748957, pf6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    ol.d3(new uyb(a3cVar, arrayList, tL_messages_inactiveChats, (byte) 2));
                    return;
                }
                return;
            case 15:
                q4c q4cVar = (q4c) obj;
                if (tLObject != null) {
                    q4cVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    q4cVar.getClass();
                    return;
                }
            case 16:
                j7c j7cVar = (j7c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    zg7.s1(j7cVar.e).X3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        ol.e3(new ieb(j7cVar, updates, (byte) 25), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ol.d3(new ieb((p9c) obj, tLObject, (byte) 28));
                return;
            case 18:
                acc accVar = (acc) obj;
                accVar.getClass();
                ol.d3(new uyb((byte) 6, accVar, tL_error, tLObject));
                return;
            case 19:
                int i4 = UndoView.j0;
                ol.d3(new cac((UndoView) obj, tLObject, (byte) 6));
                return;
            case 20:
                ygc ygcVar = (ygc) obj;
                ygcVar.getClass();
                ol.d3(new cac(ygcVar, tLObject, (byte) 8));
                return;
            case 21:
                chc chcVar = (chc) obj;
                chcVar.getClass();
                ol.d3(new cac(chcVar, tLObject, (byte) 9));
                return;
            case 22:
                ol.d3(new cac((thc) obj, tLObject, (byte) 10));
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
                ol.d3(new iqc(wallpapersListActivity, (byte) 23));
                return;
            case 26:
                s2d s2dVar = (s2d) obj;
                if (tLObject != null) {
                    ol.d3(new qzc(s2dVar, tLObject, (byte) 4));
                    return;
                }
                return;
            case 27:
                ol.d3(new qzc((h4d) obj, tLObject, (byte) 9));
                return;
            default:
                ol.d3(new qzc(tLObject, (b7d) obj, (byte) 20));
                return;
        }
    }
}
