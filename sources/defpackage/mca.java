package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.WallpapersListActivity;
public final class mca implements RequestDelegate {
    public final byte a;
    public final Object b;

    public mca(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.g3(new ay9((oca) obj, tLObject, (byte) 20));
                return;
            case 1:
                bm.g3(new dra((zsa) obj, tL_error, tLObject, (byte) 1));
                return;
            case 2:
                bm.g3(new c7b(tLObject, (gr9) obj, (byte) 1));
                return;
            case 3:
                bm.g3(new c7b((r8b) obj, tLObject, (byte) 3));
                return;
            case 4:
                wbb wbbVar = (wbb) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    en7.a0(wbbVar.i1).n1(new ArrayList(Arrays.asList(wbbVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 5:
                bm.g3(new tfb((StickersActivity) obj, (byte) 1));
                return;
            case 6:
                bm.g3(new dra((ngb) obj, tL_error, tLObject, (byte) 24));
                return;
            case 7:
                bm.g3(new c7b((xw1) obj, tL_error, (byte) 11));
                return;
            case 8:
                bm.g3(new mcb((mlb) obj, (byte) 7));
                return;
            case 9:
                bm.g3(new c7b((mhb) obj, tLObject, (byte) 12));
                return;
            case 10:
                bm.g3(new c7b((nhb) obj, tLObject, (byte) 14));
                return;
            case 11:
                bm.g3(new ijb((hkb) obj, tLObject, (byte) 1));
                return;
            case 12:
                bm.g3(new ijb((vkb) obj, tLObject, (byte) 2));
                return;
            case 13:
                cac cacVar = (cac) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_messages_inactiveChats.chats.size(); i++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                        int currentTime = (cacVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = wi6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = wi6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = wi6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (bf2.n0(chat)) {
                            arrayList.add(wi6.a0("InactiveChatSignature", null, 2131748883, wi6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (bf2.T(chat)) {
                            arrayList.add(wi6.a0("InactiveChannelSignature", null, 2131748884, G));
                        } else {
                            arrayList.add(wi6.a0("InactiveChatSignature", null, 2131748883, wi6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    bm.g3(new djb(cacVar, arrayList, tL_messages_inactiveChats, (byte) 15));
                    return;
                }
                return;
            case 14:
                sbc sbcVar = (sbc) obj;
                if (tLObject != null) {
                    sbcVar.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    sbcVar.getClass();
                    return;
                }
            case 15:
                kec kecVar = (kec) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pk7.u1(kecVar.e).b4(updates, false);
                    if (!updates.chats.isEmpty()) {
                        bm.h3(new ijb(kecVar, updates, (byte) 28), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                bm.g3(new pfc((qgc) obj, tLObject, (byte) 1));
                return;
            case 17:
                cjc cjcVar = (cjc) obj;
                cjcVar.getClass();
                bm.g3(new djb(cjcVar, tL_error, tLObject, (byte) 19));
                return;
            case 18:
                int i2 = UndoView.j0;
                bm.g3(new pfc((UndoView) obj, tLObject, (byte) 9));
                return;
            case 19:
                bm.g3(new pfc((vmc) obj, tLObject, (byte) 11));
                return;
            case 20:
                znc zncVar = (znc) obj;
                zncVar.getClass();
                bm.g3(new pfc(zncVar, tLObject, (byte) 12));
                return;
            case 21:
                doc docVar = (doc) obj;
                docVar.getClass();
                bm.g3(new pfc(docVar, tLObject, (byte) 13));
                return;
            case 22:
                bm.g3(new pfc((toc) obj, tLObject, (byte) 14));
                return;
            case 23:
                bm.g3(new djb((cpc) obj, tLObject, tL_error, (byte) 20));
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
                bm.g3(new j6d(wallpapersListActivity, (byte) 7));
                return;
            case 27:
                nad nadVar = (nad) obj;
                if (tLObject != null) {
                    bm.g3(new c5d(nadVar, tLObject, (byte) 12));
                    return;
                }
                return;
            case 28:
                bm.g3(new c5d((bcd) obj, tLObject, (byte) 17));
                return;
            default:
                bm.g3(new c5d(tLObject, (yed) obj, (byte) 27));
                return;
        }
    }
}
