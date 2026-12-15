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
public final class uv9 implements RequestDelegate {
    public final byte a;
    public final Object b;

    public uv9(Object obj, byte b) {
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
                bm.f3(new eq9((vv9) obj, tLObject, tL_error, (byte) 4));
                return;
            case 1:
                bz9 bz9Var = (bz9) obj;
                int i2 = bz9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    lj7.s1(i2).k4(groupcall.users, false);
                    lj7.s1(i2).d4(groupcall.chats, false);
                    if (bz9Var.P != null && !bz9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (si3.n(groupcall.participants.get(i).peer) == bz9Var.b) {
                                    bz9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = bz9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = bz9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = bz9.J(tL_groupCallParticipantVideo);
                            bz9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, bz9Var.Q, si3.n(bz9Var.y.peer));
                            bm.f3(new ty9(bz9Var, bz9Var.y.video.endpoint, (byte) 1));
                            return;
                        }
                        bm.f3(new wy9(bz9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                bm.f3(new ty9((qaa) obj, tLObject, (byte) 15));
                return;
            case 3:
                bm.f3(new eq9((dra) obj, tL_error, tLObject, (byte) 25));
                return;
            case 4:
                bm.f3(new ara(tLObject, (hp9) obj, (byte) 21));
                return;
            case 5:
                bm.f3(new ara((u6b) obj, tLObject, (byte) 23));
                return;
            case 6:
                aab aabVar = (aab) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    zl7.a0(aabVar.i1).n1(new ArrayList(Arrays.asList(aabVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 7:
                bm.f3(new vdb((StickersActivity) obj, (byte) 1));
                return;
            case 8:
                bm.f3(new jza((peb) obj, tL_error, tLObject, (byte) 16));
                return;
            case 9:
                bm.f3(new seb((Object) ((ex1) obj), (Object) tL_error, (byte) 1));
                return;
            case 10:
                bm.f3(new x8b((jjb) obj, (byte) 9));
                return;
            case 11:
                bm.f3(new seb((Object) ((pfb) obj), tLObject, (byte) 2));
                return;
            case 12:
                bm.f3(new seb((Object) ((qfb) obj), tLObject, (byte) 4));
                return;
            case 13:
                bm.f3(new seb((Object) ((dib) obj), tLObject, (byte) 19));
                return;
            case 14:
                bm.f3(new seb((Object) ((sib) obj), tLObject, (byte) 20));
                return;
            case 15:
                j7c j7cVar = (j7c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (j7cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = hi6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = hi6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = hi6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (bf2.n0(chat)) {
                            arrayList.add(hi6.a0("InactiveChatSignature", null, 2131748932, hi6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (bf2.T(chat)) {
                            arrayList.add(hi6.a0("InactiveChannelSignature", null, 2131748933, G));
                        } else {
                            arrayList.add(hi6.a0("InactiveChatSignature", null, 2131748932, hi6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    bm.f3(new fub(j7cVar, arrayList, tL_messages_inactiveChats, (byte) 7));
                    return;
                }
                return;
            case 16:
                z8c z8cVar = (z8c) obj;
                if (tLObject != null) {
                    z8cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    z8cVar.getClass();
                    return;
                }
            case 17:
                rbc rbcVar = (rbc) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    lj7.s1(rbcVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        bm.g3(new gsb(rbcVar, updates, (byte) 16), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                bm.f3(new gsb((xdc) obj, tLObject, (byte) 19));
                return;
            case 19:
                jgc jgcVar = (jgc) obj;
                jgcVar.getClass();
                bm.f3(new fub(jgcVar, tL_error, tLObject, (byte) 11));
                return;
            case 20:
                int i4 = UndoView.j0;
                bm.f3(new gsb((UndoView) obj, tLObject, (byte) 27));
                return;
            case 21:
                dlc dlcVar = (dlc) obj;
                dlcVar.getClass();
                bm.f3(new gsb(dlcVar, tLObject, (byte) 29));
                return;
            case 22:
                ilc ilcVar = (ilc) obj;
                ilcVar.getClass();
                bm.f3(new hlc(ilcVar, tLObject, (byte) 0));
                return;
            case 23:
                bm.f3(new hlc((ylc) obj, tLObject, (byte) 1));
                return;
            case 24:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                return;
            case 25:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                return;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                bm.f3(new z2d(wallpapersListActivity, (byte) 6));
                return;
            case 27:
                c7d c7dVar = (c7d) obj;
                if (tLObject != null) {
                    bm.f3(new xxc(c7dVar, tLObject, (byte) 25));
                    return;
                }
                return;
            case 28:
                bm.f3(new r8d((s8d) obj, tLObject, (byte) 0));
                return;
            default:
                bm.f3(new r8d(tLObject, (mbd) obj));
                return;
        }
    }
}
