package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.WallpapersListActivity;
public final class oka implements RequestDelegate {
    public final byte a;
    public final Object b;

    public oka(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        String G;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pm.h3(new lea((pka) obj, jxbVar, tLObject, (byte) 4));
                return;
            case 1:
                pm.h3(new jua(tLObject, (pk9) obj, (byte) 15));
                return;
            case 2:
                pm.h3(new jua((c0b) obj, tLObject, (byte) 17));
                return;
            case 3:
                e3b e3bVar = (e3b) obj;
                if (loa.d(flb.boolTrue, tLObject)) {
                    wi7.c0(e3bVar.l1).p1(new ArrayList(Arrays.asList(e3bVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 4:
                pm.h3(new r6b((StickersActivity) obj, (byte) 1));
                return;
            case 5:
                pm.h3(new lea((l7b) obj, jxbVar, tLObject, (byte) 27));
                return;
            case 6:
                pm.h3(new jua((vv1) obj, jxbVar, (byte) 25));
                return;
            case 7:
                pm.h3(new jva((ecb) obj, (byte) 20));
                return;
            case 8:
                pm.h3(new jua((g8b) obj, tLObject, (byte) 26));
                return;
            case 9:
                pm.h3(new jua((h8b) obj, tLObject, (byte) 27));
                return;
            case 10:
                pm.h3(new q8b((bbb) obj, tLObject, (byte) 15));
                return;
            case 11:
                pm.h3(new q8b((qbb) obj, tLObject, (byte) 16));
                return;
            case 12:
                a4f a4fVar = (a4f) obj;
                if (jxbVar == null) {
                    knd kndVar = (knd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < kndVar.chats.size(); i++) {
                        iqb iqbVar = kndVar.chats.get(i);
                        int currentTime = (a4fVar.getConnectionsManager().getCurrentTime() - kndVar.dates.get(i).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = rf6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = rf6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = rf6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (gd2.n0(iqbVar)) {
                            arrayList.add(rf6.a0("InactiveChatSignature", null, 2131748853, rf6.G(iqbVar.participants_count, "Members", new Object[0]), G));
                        } else if (gd2.T(iqbVar)) {
                            arrayList.add(rf6.a0("InactiveChannelSignature", null, 2131748854, G));
                        } else {
                            arrayList.add(rf6.a0("InactiveChatSignature", null, 2131748853, rf6.G(iqbVar.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    pm.h3(new w7b(a4fVar, arrayList, kndVar, (byte) 18));
                    return;
                }
                return;
            case 13:
                r5f r5fVar = (r5f) obj;
                if (tLObject != null) {
                    r5fVar.getMessagesController().d4((g8d) tLObject, false);
                    return;
                } else {
                    r5fVar.getClass();
                    return;
                }
            case 14:
                z7f z7fVar = (z7f) obj;
                if (tLObject != null) {
                    g8d g8dVar = (g8d) tLObject;
                    gg7.w1(z7fVar.e).d4(g8dVar, false);
                    if (!g8dVar.chats.isEmpty()) {
                        pm.i3(new mwe(z7fVar, g8dVar, (byte) 12), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                pm.h3(new mwe((paf) obj, tLObject, (byte) 16));
                return;
            case 16:
                ddf ddfVar = (ddf) obj;
                ddfVar.getClass();
                pm.h3(new w7b((byte) 23, ddfVar, jxbVar, tLObject));
                return;
            case 17:
                int i2 = UndoView.m0;
                pm.h3(new mwe((UndoView) obj, tLObject, (byte) 25));
                return;
            case 18:
                pm.h3(new mwe((h01) obj, tLObject, (byte) 27));
                return;
            case 19:
                zhf zhfVar = (zhf) obj;
                zhfVar.getClass();
                pm.h3(new mwe(zhfVar, tLObject, (byte) 28));
                return;
            case 20:
                p39 p39Var = (p39) obj;
                p39Var.getClass();
                pm.h3(new mwe(p39Var, tLObject, (byte) 29));
                return;
            case 21:
                pm.h3(new nif((qif) obj, tLObject, (byte) 0));
                return;
            case 22:
                ((VideoAds) obj).lambda$load$1(tLObject, jxbVar);
                return;
            case 23:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, jxbVar);
                return;
            case 24:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                pm.h3(new b5g(wallpapersListActivity, (byte) 0));
                return;
            case 25:
                i5g i5gVar = (i5g) obj;
                if (tLObject != null) {
                    pm.h3(new d5g(i5gVar, tLObject, (byte) 2));
                    return;
                }
                return;
            case 26:
                pm.h3(new d5g((v6g) obj, tLObject, (byte) 7));
                return;
            default:
                pm.h3(new d5g(tLObject, (p9g) obj, (byte) 17));
                return;
        }
    }
}
