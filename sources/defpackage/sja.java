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
public final class sja implements RequestDelegate {
    public final byte a;
    public final Object b;

    public sja(Object obj, byte b) {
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
                an.h3(new tja((vja) obj, tLObject, (byte) 0));
                return;
            case 1:
                an.h3(new kta((h0b) obj, tL_error, tLObject, (byte) 3));
                return;
            case 2:
                an.h3(new jbb(tLObject, (rx9) obj, (byte) 13));
                return;
            case 3:
                an.h3(new jbb((jgb) obj, tLObject, (byte) 15));
                return;
            case 4:
                njb njbVar = (njb) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    at7.b0(njbVar.l1).o1(new ArrayList(Arrays.asList(njbVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 5:
                an.h3(new hnb((StickersActivity) obj, (byte) 1));
                return;
            case 6:
                an.h3(new kta((bob) obj, tL_error, tLObject, (byte) 26));
                return;
            case 7:
                an.h3(new jbb((ry1) obj, tL_error, (byte) 23));
                return;
            case 8:
                an.h3(new tcb((btb) obj, (byte) 18));
                return;
            case 9:
                an.h3(new jbb((apb) obj, tLObject, (byte) 24));
                return;
            case 10:
                an.h3(new jbb((bpb) obj, tLObject, (byte) 26));
                return;
            case 11:
                an.h3(new lpb((urb) obj, tLObject, (byte) 13));
                return;
            case 12:
                an.h3(new lpb((ksb) obj, tLObject, (byte) 14));
                return;
            case 13:
                d1e d1eVar = (d1e) obj;
                if (tL_error == null) {
                    jmc jmcVar = (jmc) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jmcVar.chats.size(); i++) {
                        TLRPC.Chat chat = jmcVar.chats.get(i);
                        int currentTime = (d1eVar.getConnectionsManager().getCurrentTime() - jmcVar.dates.get(i).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = qo6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = qo6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = qo6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (yg2.n0(chat)) {
                            arrayList.add(qo6.a0("InactiveChatSignature", null, 2131748853, qo6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (yg2.T(chat)) {
                            arrayList.add(qo6.a0("InactiveChannelSignature", null, 2131748854, G));
                        } else {
                            arrayList.add(qo6.a0("InactiveChatSignature", null, 2131748853, qo6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    an.h3(new yob(d1eVar, arrayList, jmcVar, (byte) 17));
                    return;
                }
                return;
            case 14:
                u2e u2eVar = (u2e) obj;
                if (tLObject != null) {
                    u2eVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    u2eVar.getClass();
                    return;
                }
            case 15:
                m5e m5eVar = (m5e) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kq7.w1(m5eVar.e).f4(updates, false);
                    if (!updates.chats.isEmpty()) {
                        an.i3(new rud(m5eVar, updates, (byte) 10), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                an.h3(new rud((a8e) obj, tLObject, (byte) 14));
                return;
            case 17:
                mae maeVar = (mae) obj;
                maeVar.getClass();
                an.h3(new yob((byte) 22, maeVar, tL_error, tLObject));
                return;
            case 18:
                int i2 = UndoView.m0;
                an.h3(new rud((UndoView) obj, tLObject, (byte) 22));
                return;
            case 19:
                an.h3(new rud((hee) obj, tLObject, (byte) 24));
                return;
            case 20:
                mfe mfeVar = (mfe) obj;
                mfeVar.getClass();
                an.h3(new rud(mfeVar, tLObject, (byte) 25));
                return;
            case 21:
                qfe qfeVar = (qfe) obj;
                qfeVar.getClass();
                an.h3(new rud(qfeVar, tLObject, (byte) 26));
                return;
            case 22:
                an.h3(new rud((gge) obj, tLObject, (byte) 27));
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
                an.h3(new mre(wallpapersListActivity, (byte) 22));
                return;
            case 26:
                j3f j3fVar = (j3f) obj;
                if (tLObject != null) {
                    an.h3(new lse(j3fVar, tLObject, (byte) 28));
                    return;
                }
                return;
            case 27:
                an.h3(new f4f((x4f) obj, tLObject, (byte) 3));
                return;
            default:
                an.h3(new f4f(tLObject, (u7f) obj, (byte) 13));
                return;
        }
    }
}
