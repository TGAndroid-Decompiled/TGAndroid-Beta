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
public final class kpa implements RequestDelegate {
    public final byte a;
    public final Object b;

    public kpa(Object obj, byte b) {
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
                nm.h3(new xna((lpa) obj, tL_error, tLObject, (byte) 2));
                return;
            case 1:
                nm.h3(new r0b(tLObject, (mo9) obj, (byte) 10));
                return;
            case 2:
                nm.h3(new r0b((f5b) obj, tLObject, (byte) 12));
                return;
            case 3:
                j8b j8bVar = (j8b) obj;
                if (emb.d(hqb.boolTrue, tLObject)) {
                    xl7.b0(j8bVar.l1).o1(new ArrayList(Arrays.asList(j8bVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 4:
                nm.h3(new zbb((StickersActivity) obj, (byte) 1));
                return;
            case 5:
                nm.h3(new xna((tcb) obj, tL_error, tLObject, (byte) 25));
                return;
            case 6:
                nm.h3(new r0b((xw1) obj, tL_error, (byte) 20));
                return;
            case 7:
                nm.h3(new zya((ohb) obj, (byte) 21));
                return;
            case 8:
                nm.h3(new r0b((rdb) obj, tLObject, (byte) 21));
                return;
            case 9:
                nm.h3(new r0b((sdb) obj, tLObject, (byte) 23));
                return;
            case 10:
                nm.h3(new oeb((kgb) obj, tLObject, (byte) 10));
                return;
            case 11:
                nm.h3(new oeb((zgb) obj, tLObject, (byte) 11));
                return;
            case 12:
                dse dseVar = (dse) obj;
                if (tL_error == null) {
                    jcd jcdVar = (jcd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jcdVar.chats.size(); i++) {
                        tub tubVar = jcdVar.chats.get(i);
                        int currentTime = (dseVar.getConnectionsManager().getCurrentTime() - jcdVar.dates.get(i).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = ki6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = ki6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = ki6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (pe2.n0(tubVar)) {
                            arrayList.add(ki6.a0("InactiveChatSignature", null, 2131748853, ki6.G(tubVar.participants_count, "Members", new Object[0]), G));
                        } else if (pe2.T(tubVar)) {
                            arrayList.add(ki6.a0("InactiveChannelSignature", null, 2131748854, G));
                        } else {
                            arrayList.add(ki6.a0("InactiveChatSignature", null, 2131748853, ki6.G(tubVar.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    nm.h3(new pdb(dseVar, arrayList, jcdVar, (byte) 16));
                    return;
                }
                return;
            case 13:
                tte tteVar = (tte) obj;
                if (tLObject != null) {
                    tteVar.getMessagesController().f4((ezc) tLObject, false);
                    return;
                } else {
                    tteVar.getClass();
                    return;
                }
            case 14:
                nwe nweVar = (nwe) obj;
                if (tLObject != null) {
                    ezc ezcVar = (ezc) tLObject;
                    gj7.w1(nweVar.e).f4(ezcVar, false);
                    if (!ezcVar.chats.isEmpty()) {
                        nm.i3(new joe(nweVar, ezcVar, (byte) 7), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                nm.h3(new joe((yye) obj, tLObject, (byte) 11));
                return;
            case 16:
                f1f f1fVar = (f1f) obj;
                f1fVar.getClass();
                nm.h3(new pdb(f1fVar, tL_error, tLObject, (byte) 21));
                return;
            case 17:
                int i2 = UndoView.m0;
                nm.h3(new joe((UndoView) obj, tLObject, (byte) 19));
                return;
            case 18:
                nm.h3(new joe((z4f) obj, tLObject, (byte) 21));
                return;
            case 19:
                b6f b6fVar = (b6f) obj;
                b6fVar.getClass();
                nm.h3(new joe(b6fVar, tLObject, (byte) 22));
                return;
            case 20:
                f6f f6fVar = (f6f) obj;
                f6fVar.getClass();
                nm.h3(new joe(f6fVar, tLObject, (byte) 23));
                return;
            case 21:
                nm.h3(new joe((u6f) obj, tLObject, (byte) 24));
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
                nm.h3(new ehf(wallpapersListActivity, (byte) 25));
                return;
            case 25:
                ttf ttfVar = (ttf) obj;
                if (tLObject != null) {
                    nm.h3(new qkf(ttfVar, tLObject, (byte) 25));
                    return;
                }
                return;
            case 26:
                nm.h3(new gvf((hvf) obj, tLObject, (byte) 0));
                return;
            default:
                nm.h3(new gvf(tLObject, (eyf) obj));
                return;
        }
    }
}
