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
public final class dra implements RequestDelegate {
    public final byte a;
    public final Object b;

    public dra(Object obj, byte b) {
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
                nm.h3(new uka((era) obj, tL_error, tLObject, (byte) 4));
                return;
            case 1:
                nm.h3(new o1b(tLObject, (fq9) obj, (byte) 15));
                return;
            case 2:
                nm.h3(new o1b((y6b) obj, tLObject, (byte) 17));
                return;
            case 3:
                cab cabVar = (cab) obj;
                if (mob.d(psb.boolTrue, tLObject)) {
                    cn7.c0(cabVar.l1).p1(new ArrayList(Arrays.asList(cabVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 4:
                nm.h3(new sdb((StickersActivity) obj, (byte) 1));
                return;
            case 5:
                nm.h3(new uka((meb) obj, tL_error, tLObject, (byte) 27));
                return;
            case 6:
                nm.h3(new o1b((xw1) obj, tL_error, (byte) 25));
                return;
            case 7:
                nm.h3(new qwa((jjb) obj, (byte) 23));
                return;
            case 8:
                nm.h3(new o1b((kfb) obj, tLObject, (byte) 26));
                return;
            case 9:
                nm.h3(new o1b((lfb) obj, tLObject, (byte) 28));
                return;
            case 10:
                nm.h3(new ufb((fib) obj, tLObject, (byte) 15));
                return;
            case 11:
                nm.h3(new ufb((uib) obj, tLObject, (byte) 16));
                return;
            case 12:
                eve eveVar = (eve) obj;
                if (tL_error == null) {
                    dfd dfdVar = (dfd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < dfdVar.chats.size(); i++) {
                        bxb bxbVar = dfdVar.chats.get(i);
                        int currentTime = (eveVar.getConnectionsManager().getCurrentTime() - dfdVar.dates.get(i).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = fj6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = fj6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = fj6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (qe2.n0(bxbVar)) {
                            arrayList.add(fj6.a0("InactiveChatSignature", null, 2131748853, fj6.G(bxbVar.participants_count, "Members", new Object[0]), G));
                        } else if (qe2.T(bxbVar)) {
                            arrayList.add(fj6.a0("InactiveChannelSignature", null, 2131748854, G));
                        } else {
                            arrayList.add(fj6.a0("InactiveChatSignature", null, 2131748853, fj6.G(bxbVar.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    nm.h3(new bfb(eveVar, arrayList, dfdVar, (byte) 18));
                    return;
                }
                return;
            case 13:
                wwe wweVar = (wwe) obj;
                if (tLObject != null) {
                    wweVar.getMessagesController().d4((y1d) tLObject, false);
                    return;
                } else {
                    wweVar.getClass();
                    return;
                }
            case 14:
                rze rzeVar = (rze) obj;
                if (tLObject != null) {
                    y1d y1dVar = (y1d) tLObject;
                    mk7.w1(rzeVar.e).d4(y1dVar, false);
                    if (!y1dVar.chats.isEmpty()) {
                        nm.i3(new lne(rzeVar, y1dVar, (byte) 12), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                nm.h3(new lne((h2f) obj, tLObject, (byte) 16));
                return;
            case 16:
                x4f x4fVar = (x4f) obj;
                x4fVar.getClass();
                nm.h3(new bfb((byte) 23, x4fVar, tL_error, tLObject));
                return;
            case 17:
                int i2 = UndoView.m0;
                nm.h3(new lne((UndoView) obj, tLObject, (byte) 25));
                return;
            case 18:
                nm.h3(new lne((q8f) obj, tLObject, (byte) 27));
                return;
            case 19:
                t9f t9fVar = (t9f) obj;
                t9fVar.getClass();
                nm.h3(new lne(t9fVar, tLObject, (byte) 28));
                return;
            case 20:
                x9f x9fVar = (x9f) obj;
                x9fVar.getClass();
                nm.h3(new lne(x9fVar, tLObject, (byte) 29));
                return;
            case 21:
                nm.h3(new jaf((naf) obj, tLObject, (byte) 0));
                return;
            case 22:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                return;
            case 23:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                return;
            case 24:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                nm.h3(new wvf(wallpapersListActivity, (byte) 3));
                return;
            case 25:
                pxf pxfVar = (pxf) obj;
                if (tLObject != null) {
                    nm.h3(new jxf(pxfVar, tLObject, (byte) 2));
                    return;
                }
                return;
            case 26:
                nm.h3(new jxf((dzf) obj, tLObject, (byte) 7));
                return;
            default:
                nm.h3(new jxf(tLObject, (y1g) obj, (byte) 17));
                return;
        }
    }
}
