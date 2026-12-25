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
public final class aja implements RequestDelegate {
    public final byte a;
    public final Object b;

    public aja(Object obj, byte b) {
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
                cn.g3(new qy9((cja) obj, tLObject, (byte) 28));
                return;
            case 1:
                cn.g3(new pxa((pza) obj, tL_error, tLObject, (byte) 2));
                return;
            case 2:
                cn.g3(new xab(tLObject, (yw9) obj, (byte) 11));
                return;
            case 3:
                cn.g3(new xab((qfb) obj, tLObject, (byte) 13));
                return;
            case 4:
                vib vibVar = (vib) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    qs7.a0(vibVar.l1).n1(new ArrayList(Arrays.asList(vibVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 5:
                cn.g3(new pmb((StickersActivity) obj, (byte) 1));
                return;
            case 6:
                cn.g3(new pxa((jnb) obj, tL_error, tLObject, (byte) 25));
                return;
            case 7:
                cn.g3(new xab((wy1) obj, tL_error, (byte) 21));
                return;
            case 8:
                cn.g3(new gab((jsb) obj, (byte) 20));
                return;
            case 9:
                cn.g3(new xab((iob) obj, tLObject, (byte) 22));
                return;
            case 10:
                cn.g3(new xab((job) obj, tLObject, (byte) 24));
                return;
            case 11:
                cn.g3(new epb((crb) obj, tLObject, (byte) 11));
                return;
            case 12:
                cn.g3(new epb((srb) obj, tLObject, (byte) 12));
                return;
            case 13:
                qgc qgcVar = (qgc) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_messages_inactiveChats.chats.size(); i++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                        int currentTime = (qgcVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = uo6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = uo6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = uo6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (fh2.n0(chat)) {
                            arrayList.add(uo6.a0("InactiveChatSignature", null, 2131748853, uo6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (fh2.T(chat)) {
                            arrayList.add(uo6.a0("InactiveChannelSignature", null, 2131748854, G));
                        } else {
                            arrayList.add(uo6.a0("InactiveChatSignature", null, 2131748853, uo6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    cn.g3(new gob(qgcVar, arrayList, tL_messages_inactiveChats, (byte) 16));
                    return;
                }
                return;
            case 14:
                gic gicVar = (gic) obj;
                if (tLObject != null) {
                    gicVar.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    gicVar.getClass();
                    return;
                }
            case 15:
                ykc ykcVar = (ykc) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    cq7.w1(ykcVar.e).e4(updates, false);
                    if (!updates.chats.isEmpty()) {
                        cn.h3(new wbc(ykcVar, updates, (byte) 8), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                cn.g3(new wbc((onc) obj, tLObject, (byte) 12));
                return;
            case 17:
                zpc zpcVar = (zpc) obj;
                zpcVar.getClass();
                cn.g3(new gob(zpcVar, tL_error, tLObject, (byte) 21));
                return;
            case 18:
                int i2 = UndoView.m0;
                cn.g3(new wbc((UndoView) obj, tLObject, (byte) 20));
                return;
            case 19:
                cn.g3(new wbc((utc) obj, tLObject, (byte) 22));
                return;
            case 20:
                yuc yucVar = (yuc) obj;
                yucVar.getClass();
                cn.g3(new wbc(yucVar, tLObject, (byte) 23));
                return;
            case 21:
                cvc cvcVar = (cvc) obj;
                cvcVar.getClass();
                cn.g3(new wbc(cvcVar, tLObject, (byte) 24));
                return;
            case 22:
                cn.g3(new wbc((svc) obj, tLObject, (byte) 25));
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
                cn.g3(new z5d(wallpapersListActivity, (byte) 24));
                return;
            case 26:
                tid tidVar = (tid) obj;
                if (tLObject != null) {
                    cn.g3(new l9d(tidVar, tLObject, (byte) 26));
                    return;
                }
                return;
            case 27:
                cn.g3(new xjd((hkd) obj, tLObject, (byte) 1));
                return;
            default:
                cn.g3(new xjd(tLObject, (fnd) obj, (byte) 11));
                return;
        }
    }
}
