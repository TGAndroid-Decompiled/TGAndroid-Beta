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
public final class hv9 implements RequestDelegate {
    public final byte a;
    public final Object b;

    public hv9(Object obj, byte b) {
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
                mv9 mv9Var = (mv9) obj;
                int i2 = mv9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    yg7.s1(i2).i4(groupcall.users, false);
                    yg7.s1(i2).b4(groupcall.chats, false);
                    if (mv9Var.P != null && !mv9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (uh3.n(groupcall.participants.get(i).peer) == mv9Var.b) {
                                    mv9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = mv9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = mv9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = mv9.J(tL_groupCallParticipantVideo);
                            mv9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, mv9Var.Q, uh3.n(mv9Var.y.peer));
                            ol.d3(new zo9(mv9Var, mv9Var.y.video.endpoint, (byte) 12));
                            return;
                        }
                        ol.d3(new gv9(mv9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ol.d3(new zo9((b7a) obj, tLObject, (byte) 26));
                return;
            case 2:
                ol.d3(new hs9((Object) ((gna) obj), tL_error, tLObject, (byte) 21));
                return;
            case 3:
                ol.d3(new jca(tLObject, (an9) obj, (byte) 29));
                return;
            case 4:
                ol.d3(new o2b((s2b) obj, tLObject, (byte) 1));
                return;
            case 5:
                v5b v5bVar = (v5b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    oj7.a0(v5bVar.i1).k1(new ArrayList(Arrays.asList(v5bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 6:
                ol.d3(new r9b((StickersActivity) obj, (byte) 1));
                return;
            case 7:
                ol.d3(new iya((mab) obj, tL_error, tLObject, (byte) 11));
                return;
            case 8:
                ol.d3(new o2b((yw1) obj, tL_error, (byte) 9));
                return;
            case 9:
                ol.d3(new eoa((cfb) obj, (byte) 26));
                return;
            case 10:
                ol.d3(new o2b((kbb) obj, tLObject, (byte) 10));
                return;
            case 11:
                ol.d3(new o2b((lbb) obj, tLObject, (byte) 12));
                return;
            case 12:
                ol.d3(new o2b((vdb) obj, tLObject, (byte) 28));
                return;
            case 13:
                ol.d3(new o2b((leb) obj, tLObject, (byte) 29));
                return;
            case 14:
                z2c z2cVar = (z2c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (z2cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = of6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = of6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = of6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (ne2.n0(chat)) {
                            arrayList.add(of6.a0("InactiveChatSignature", null, 2131748957, of6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (ne2.T(chat)) {
                            arrayList.add(of6.a0("InactiveChannelSignature", null, 2131748958, G));
                        } else {
                            arrayList.add(of6.a0("InactiveChatSignature", null, 2131748957, of6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    ol.d3(new tyb(z2cVar, arrayList, tL_messages_inactiveChats, (byte) 2));
                    return;
                }
                return;
            case 15:
                p4c p4cVar = (p4c) obj;
                if (tLObject != null) {
                    p4cVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    p4cVar.getClass();
                    return;
                }
            case 16:
                i7c i7cVar = (i7c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    yg7.s1(i7cVar.e).X3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        ol.e3(new heb(i7cVar, updates, (byte) 25), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ol.d3(new heb((o9c) obj, tLObject, (byte) 28));
                return;
            case 18:
                zbc zbcVar = (zbc) obj;
                zbcVar.getClass();
                ol.d3(new tyb((byte) 6, zbcVar, tL_error, tLObject));
                return;
            case 19:
                int i4 = UndoView.j0;
                ol.d3(new bac((UndoView) obj, tLObject, (byte) 6));
                return;
            case 20:
                xgc xgcVar = (xgc) obj;
                xgcVar.getClass();
                ol.d3(new bac(xgcVar, tLObject, (byte) 8));
                return;
            case 21:
                bhc bhcVar = (bhc) obj;
                bhcVar.getClass();
                ol.d3(new bac(bhcVar, tLObject, (byte) 9));
                return;
            case 22:
                ol.d3(new bac((shc) obj, tLObject, (byte) 10));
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
                ol.d3(new hqc(wallpapersListActivity, (byte) 23));
                return;
            case 26:
                r2d r2dVar = (r2d) obj;
                if (tLObject != null) {
                    ol.d3(new pzc(r2dVar, tLObject, (byte) 4));
                    return;
                }
                return;
            case 27:
                ol.d3(new pzc((g4d) obj, tLObject, (byte) 9));
                return;
            default:
                ol.d3(new pzc(tLObject, (a7d) obj, (byte) 20));
                return;
        }
    }
}
