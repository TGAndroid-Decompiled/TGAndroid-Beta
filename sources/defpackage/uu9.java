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
public final class uu9 implements RequestDelegate {
    public final byte a;
    public final Object b;

    public uu9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String G;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new zt9((vu9) obj, tLObject, tL_error, (byte) 1));
                return;
            case 1:
                cy9 cy9Var = (cy9) obj;
                int i = cy9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    xi7.s1(i).k4(groupcall.users, false);
                    xi7.s1(i).d4(groupcall.chats, false);
                    if (cy9Var.P != null && !cy9Var.w) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < groupcall.participants.size()) {
                                if (gi3.n(groupcall.participants.get(i2).peer) == cy9Var.b) {
                                    cy9Var.y = groupcall.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = cy9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = cy9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = cy9.J(tL_groupCallParticipantVideo);
                            cy9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, cy9Var.Q, gi3.n(cy9Var.y.peer));
                            bm.f3(new wx9(cy9Var, cy9Var.y.video.endpoint, (byte) 0));
                            return;
                        }
                        bm.f3(new vx9(cy9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                bm.f3(new wx9((q9a) obj, tLObject, (byte) 14));
                return;
            case 3:
                bm.f3(new zt9((xpa) obj, tL_error, tLObject, (byte) 22));
                return;
            case 4:
                bm.f3(new fqa(tLObject, (xx9) obj, (byte) 20));
                return;
            case 5:
                bm.f3(new fqa((j5b) obj, tLObject, (byte) 22));
                return;
            case 6:
                p8b p8bVar = (p8b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ml7.a0(p8bVar.i1).l1(new ArrayList(Arrays.asList(p8bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 7:
                bm.f3(new jcb((StickersActivity) obj, (byte) 1));
                return;
            case 8:
                bm.f3(new n0b((fdb) obj, tL_error, tLObject, (byte) 13));
                return;
            case 9:
                bm.f3(new xdb((hx1) obj, tL_error, (byte) 0));
                return;
            case 10:
                bm.f3(new n7b((vhb) obj, (byte) 8));
                return;
            case 11:
                bm.f3(new xdb((feb) obj, tLObject, (byte) 1));
                return;
            case 12:
                bm.f3(new xdb((geb) obj, tLObject, (byte) 3));
                return;
            case 13:
                bm.f3(new xdb((pgb) obj, tLObject, (byte) 19));
                return;
            case 14:
                bm.f3(new xdb((ehb) obj, tLObject, (byte) 20));
                return;
            case 15:
                p5c p5cVar = (p5c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (p5cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = kh6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = kh6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = kh6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (we2.n0(chat)) {
                            arrayList.add(kh6.a0("InactiveChatSignature", null, 2131748949, kh6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (we2.T(chat)) {
                            arrayList.add(kh6.a0("InactiveChannelSignature", null, 2131748950, G));
                        } else {
                            arrayList.add(kh6.a0("InactiveChatSignature", null, 2131748949, kh6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    bm.f3(new izb(p5cVar, arrayList, tL_messages_inactiveChats, (byte) 4));
                    return;
                }
                return;
            case 16:
                f7c f7cVar = (f7c) obj;
                if (tLObject != null) {
                    f7cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    f7cVar.getClass();
                    return;
                }
            case 17:
                x9c x9cVar = (x9c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    xi7.s1(x9cVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        bm.g3(new rqb(x9cVar, updates, (byte) 16), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                bm.f3(new rqb((dcc) obj, tLObject, (byte) 19));
                return;
            case 19:
                oec oecVar = (oec) obj;
                oecVar.getClass();
                bm.f3(new izb((Object) oecVar, tL_error, (Object) tLObject, (byte) 8));
                return;
            case 20:
                int i4 = UndoView.j0;
                bm.f3(new rqb((UndoView) obj, tLObject, (byte) 27));
                return;
            case 21:
                njc njcVar = (njc) obj;
                njcVar.getClass();
                bm.f3(new rqb(njcVar, tLObject, (byte) 29));
                return;
            case 22:
                sjc sjcVar = (sjc) obj;
                sjcVar.getClass();
                bm.f3(new rjc(sjcVar, tLObject, (byte) 0));
                return;
            case 23:
                bm.f3(new rjc((ikc) obj, tLObject, (byte) 1));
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
                bm.f3(new e2d(wallpapersListActivity, (byte) 5));
                return;
            case 27:
                j5d j5dVar = (j5d) obj;
                if (tLObject != null) {
                    bm.f3(new gwc(j5dVar, tLObject, (byte) 25));
                    return;
                }
                return;
            case 28:
                bm.f3(new w6d((x6d) obj, tLObject, (byte) 0));
                return;
            default:
                bm.f3(new w6d(tLObject, (r9d) obj));
                return;
        }
    }
}
