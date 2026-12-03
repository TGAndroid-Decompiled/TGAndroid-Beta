package defpackage;

import android.location.Location;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class d1a implements Runnable {
    public final byte a;
    public final Object b;

    public d1a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sh5 sh5Var = (sh5) obj;
                sh5Var.dismiss();
                l11.u(sh5Var.getContext(), qf6.M0(2131746332, null));
                return;
            case 1:
                l1a l1aVar = (l1a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = l1aVar.d;
                qe4.H(i).z(arrayList);
                qe4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    qe4.H(i);
                    if (qe4.O(((u87) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((u87) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    qe4.H(i);
                    if (!qe4.O(((u87) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((u87) arrayList2.get(i3));
                    }
                }
                pl.e3(new is9(l1aVar, arrayList3, arrayList4, (byte) 9));
                return;
            case 2:
                ((o1a) obj).invalidateSelf();
                return;
            case 3:
                ((a2a) obj).f.setVisibility(8);
                return;
            case 4:
                ((zk3) obj).p();
                return;
            case 5:
                h3a h3aVar = (h3a) obj;
                ArrayList arrayList5 = h3aVar.f;
                if (!arrayList5.isEmpty()) {
                    h3aVar.getMessagesController().Y3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    return;
                }
                return;
            case 6:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((aj8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 7:
                v3a v3aVar = (v3a) ((yt8) obj).b;
                v3aVar.R = true;
                v3aVar.O.invalidate();
                v3aVar.c.invalidate();
                return;
            case 8:
                ((y3a) obj).k();
                return;
            case 9:
                md2 md2Var = ((i4a) obj).n;
                if (md2Var != null) {
                    md2Var.invalidate();
                    return;
                }
                return;
            case 10:
                n4a n4aVar = (n4a) obj;
                n4aVar.q = false;
                n4aVar.b.run();
                return;
            case 11:
                pl.R3(((p5a) obj).c, true, true);
                return;
            case 12:
                lfc lfcVar = ((n7a) obj).Z1;
                if (lfcVar != null) {
                    lfcVar.O(true);
                    return;
                }
                return;
            case 13:
                ((g7a) obj).a();
                return;
            case 14:
                ((g8a) obj).f();
                return;
            case 15:
                new dq8(((g9a) obj).d.L.f, 14, false).show();
                return;
            case 16:
                int i4 = k9a.c0;
                new dq8(((k9a) obj).L.f, 14, false).show();
                return;
            case 17:
                pl.G3(((s9a) obj).i1);
                return;
            case 18:
                pl.e3((bba) obj);
                return;
            case 19:
                ((y9b) obj).a(null);
                return;
            case 20:
                dda ddaVar = (dda) obj;
                ddaVar.getNotificationCenter().a(ddaVar, 139);
                ddaVar.getNotificationCenter().a(ddaVar, 141);
                ddaVar.getNotificationCenter().a(ddaVar, 140);
                ddaVar.getNotificationCenter().a(ddaVar, 145);
                ddaVar.getNotificationCenter().a(ddaVar, 146);
                ddaVar.getNotificationCenter().a(ddaVar, 147);
                ddaVar.getNotificationCenter().a(ddaVar, 137);
                ddaVar.getNotificationCenter().a(ddaVar, 136);
                ddaVar.getNotificationCenter().a(ddaVar, 143);
                ddaVar.getNotificationCenter().a(ddaVar, 144);
                return;
            case 21:
                rp rpVar = (rp) obj;
                zca zcaVar = (zca) rpVar.a;
                Location location = (Location) rpVar.f;
                if (location != null) {
                    zcaVar.N(location);
                } else {
                    zcaVar.E();
                }
                rpVar.c();
                return;
            case 22:
                ((SessionsActivity) obj).m0();
                return;
            case 23:
                ((fja) obj).b.R0(1);
                return;
            case 24:
                ((dy3) obj).setVisibility(8);
                return;
            case 25:
                hka hkaVar = (hka) obj;
                dy3[] dy3VarArr = hkaVar.a;
                if (hkaVar.b != 1) {
                    for (dy3 dy3Var : dy3VarArr) {
                        ura uraVar = (ura) dy3Var.e;
                        uraVar.setAlpha(1.0f);
                        uraVar.setScaleX(1.0f);
                        uraVar.setScaleY(1.0f);
                        ((ura) dy3Var.f).setAlpha(0.0f);
                    }
                    hkaVar.F = false;
                    pl.f3(hkaVar.H, 4000L);
                    return;
                }
                hkaVar.F = !hkaVar.F;
                for (dy3 dy3Var2 : dy3VarArr) {
                    ura uraVar2 = (ura) dy3Var2.f;
                    ((ura) dy3Var2.e).setPivotX(0.0f);
                    uraVar2.setPivotX(0.0f);
                    boolean z = hkaVar.F;
                    ura uraVar3 = (ura) dy3Var2.e;
                    if (z) {
                        uraVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        uraVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        uraVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        uraVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                }
                pl.f3(hkaVar.H, 4000L);
                return;
            case 26:
                uoa uoaVar = ((rla) obj).H;
                if (uoaVar.F1) {
                    uoaVar.p1(false);
                    return;
                }
                return;
            case 27:
                ((zma) obj).a.E1(false);
                return;
            case 28:
                e eVar = ((gna) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            default:
                ((d1a) obj).run();
                return;
        }
    }
}
