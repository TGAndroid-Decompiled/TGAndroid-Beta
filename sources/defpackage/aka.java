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
public final class aka implements RequestDelegate {
    public final byte a;
    public final Object b;

    public aka(Object obj, byte b) {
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
                cn.g3(new aha((cka) obj, tLObject, (byte) 2));
                return;
            case 1:
                cn.g3(new sta((p0b) obj, tL_error, tLObject, (byte) 3));
                return;
            case 2:
                cn.g3(new abb(tLObject, (fz9) obj, (byte) 15));
                return;
            case 3:
                cn.g3(new abb((pgb) obj, tLObject, (byte) 17));
                return;
            case 4:
                ujb ujbVar = (ujb) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    et7.a0(ujbVar.l1).n1(new ArrayList(Arrays.asList(ujbVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 5:
                cn.g3(new onb((StickersActivity) obj, (byte) 1));
                return;
            case 6:
                cn.g3(new sta((iob) obj, tL_error, tLObject, (byte) 26));
                return;
            case 7:
                cn.g3(new abb((yy1) obj, tL_error, (byte) 25));
                return;
            case 8:
                cn.g3(new adb((itb) obj, (byte) 18));
                return;
            case 9:
                cn.g3(new abb((hpb) obj, tLObject, (byte) 26));
                return;
            case 10:
                cn.g3(new abb((ipb) obj, tLObject, (byte) 28));
                return;
            case 11:
                cn.g3(new rpb((bsb) obj, tLObject, (byte) 15));
                return;
            case 12:
                cn.g3(new rpb((qsb) obj, tLObject, (byte) 16));
                return;
            case 13:
                aic aicVar = (aic) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_messages_inactiveChats.chats.size(); i++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                        int currentTime = (aicVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = xo6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = xo6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = xo6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (hh2.n0(chat)) {
                            arrayList.add(xo6.a0("InactiveChatSignature", null, 2131748850, xo6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (hh2.T(chat)) {
                            arrayList.add(xo6.a0("InactiveChannelSignature", null, 2131748851, G));
                        } else {
                            arrayList.add(xo6.a0("InactiveChatSignature", null, 2131748850, xo6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    cn.g3(new fpb(aicVar, arrayList, tL_messages_inactiveChats, (byte) 17));
                    return;
                }
                return;
            case 14:
                qjc qjcVar = (qjc) obj;
                if (tLObject != null) {
                    qjcVar.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    qjcVar.getClass();
                    return;
                }
            case 15:
                imc imcVar = (imc) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pq7.v1(imcVar.e).d4(updates, false);
                    if (!updates.chats.isEmpty()) {
                        cn.h3(new y9c(imcVar, updates, (byte) 12), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                cn.g3(new y9c((voc) obj, tLObject, (byte) 16));
                return;
            case 17:
                irc ircVar = (irc) obj;
                ircVar.getClass();
                cn.g3(new fpb((byte) 22, ircVar, tL_error, tLObject));
                return;
            case 18:
                int i2 = UndoView.m0;
                cn.g3(new y9c((UndoView) obj, tLObject, (byte) 24));
                return;
            case 19:
                cn.g3(new y9c((dvc) obj, tLObject, (byte) 26));
                return;
            case 20:
                hwc hwcVar = (hwc) obj;
                hwcVar.getClass();
                cn.g3(new y9c(hwcVar, tLObject, (byte) 27));
                return;
            case 21:
                lwc lwcVar = (lwc) obj;
                lwcVar.getClass();
                cn.g3(new y9c(lwcVar, tLObject, (byte) 28));
                return;
            case 22:
                cn.g3(new y9c((bxc) obj, tLObject, (byte) 29));
                return;
            case 23:
                cn.g3(new fpb((lxc) obj, tLObject, tL_error, (byte) 23));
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
                cn.g3(new g8d(wallpapersListActivity, (byte) 21));
                return;
            case 27:
                ckd ckdVar = (ckd) obj;
                if (tLObject != null) {
                    cn.g3(new a9d(ckdVar, tLObject, (byte) 28));
                    return;
                }
                return;
            case 28:
                cn.g3(new ykd((qld) obj, tLObject, (byte) 3));
                return;
            default:
                cn.g3(new ykd(tLObject, (nod) obj, (byte) 13));
                return;
        }
    }
}
