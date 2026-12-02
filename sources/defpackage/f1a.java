package defpackage;

import android.location.Location;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class f1a implements Runnable {
    public final byte a;
    public final Object b;

    public f1a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int f;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                l1a l1aVar = (l1a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i2 = l1aVar.d;
                qe4.H(i2).z(arrayList);
                qe4.H(i2).R(arrayList2);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    qe4.H(i2);
                    if (qe4.O(((t87) arrayList.get(i3)).k, false, true).exists()) {
                        arrayList3.add((t87) arrayList.get(i3));
                    }
                }
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    qe4.H(i2);
                    if (!qe4.O(((t87) arrayList2.get(i4)).k, false, true).exists()) {
                        arrayList4.add((t87) arrayList2.get(i4));
                    }
                }
                ol.d3(new is9(l1aVar, arrayList3, arrayList4, (byte) 9));
                return;
            case 1:
                ((o1a) obj).invalidateSelf();
                return;
            case 2:
                ((a2a) obj).f.setVisibility(8);
                return;
            case 3:
                ((yk3) obj).p();
                return;
            case 4:
                h3a h3aVar = (h3a) obj;
                ArrayList arrayList5 = h3aVar.f;
                if (!arrayList5.isEmpty()) {
                    h3aVar.getMessagesController().W3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    return;
                }
                return;
            case 5:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((aj8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 6:
                v3a v3aVar = (v3a) ((yt8) obj).b;
                v3aVar.R = true;
                v3aVar.O.invalidate();
                v3aVar.c.invalidate();
                return;
            case 7:
                ((y3a) obj).k();
                return;
            case 8:
                ld2 ld2Var = ((i4a) obj).n;
                if (ld2Var != null) {
                    ld2Var.invalidate();
                    return;
                }
                return;
            case 9:
                n4a n4aVar = (n4a) obj;
                n4aVar.q = false;
                n4aVar.b.run();
                return;
            case 10:
                ol.Q3(((p5a) obj).c, true, true);
                return;
            case 11:
                lfc lfcVar = ((n7a) obj).Z1;
                if (lfcVar != null) {
                    lfcVar.O(true);
                    return;
                }
                return;
            case 12:
                ((g7a) obj).a();
                return;
            case 13:
                ((g8a) obj).f();
                return;
            case 14:
                new dq8(((g9a) obj).d.L.f, 14, false).show();
                return;
            case 15:
                int i5 = k9a.c0;
                new dq8(((k9a) obj).L.f, 14, false).show();
                return;
            case 16:
                ol.F3(((s9a) obj).i1);
                return;
            case 17:
                ol.d3((bba) obj);
                return;
            case 18:
                ((y9b) obj).a(null);
                return;
            case 19:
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
            case 20:
                qp qpVar = (qp) obj;
                zca zcaVar = (zca) qpVar.a;
                Location location = (Location) qpVar.f;
                if (location != null) {
                    zcaVar.N(location);
                } else {
                    zcaVar.E();
                }
                qpVar.c();
                return;
            case 21:
                ((SessionsActivity) obj).m0();
                return;
            case 22:
                ((fja) obj).b.R0(1);
                return;
            case 23:
                ((cy3) obj).setVisibility(8);
                return;
            case 24:
                hka hkaVar = (hka) obj;
                cy3[] cy3VarArr = hkaVar.a;
                if (hkaVar.b != 1) {
                    for (cy3 cy3Var : cy3VarArr) {
                        ura uraVar = (ura) cy3Var.e;
                        uraVar.setAlpha(1.0f);
                        uraVar.setScaleX(1.0f);
                        uraVar.setScaleY(1.0f);
                        ((ura) cy3Var.f).setAlpha(0.0f);
                    }
                    hkaVar.F = false;
                    ol.e3(hkaVar.H, 4000L);
                    return;
                }
                hkaVar.F = !hkaVar.F;
                int length = cy3VarArr.length;
                while (i < length) {
                    cy3 cy3Var2 = cy3VarArr[i];
                    ura uraVar2 = (ura) cy3Var2.f;
                    ((ura) cy3Var2.e).setPivotX(0.0f);
                    uraVar2.setPivotX(0.0f);
                    boolean z = hkaVar.F;
                    ura uraVar3 = (ura) cy3Var2.e;
                    if (z) {
                        uraVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        uraVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        uraVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        uraVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                ol.e3(hkaVar.H, 4000L);
                return;
            case 25:
                uoa uoaVar = ((qla) obj).H;
                if (uoaVar.F1) {
                    uoaVar.l1(false);
                    return;
                }
                return;
            case 26:
                ((yma) obj).a.z1(false);
                return;
            case 27:
                e eVar = ((fna) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 28:
                ((f1a) obj).run();
                return;
            default:
                eoa eoaVar = (eoa) obj;
                ArrayList arrayList6 = eoaVar.f;
                if (eoaVar.h) {
                    eoaVar.h = false;
                    ArrayList arrayList7 = new ArrayList();
                    while (i < arrayList6.size()) {
                        if (((wy9) arrayList6.get(i)).b) {
                            arrayList7.add(Long.valueOf(((wy9) arrayList6.get(i)).a));
                        }
                        i++;
                    }
                    xy9 F1 = eoaVar.y.y1.getMessagesController().F1();
                    ArrayList d = xy9.d(F1.j);
                    int i6 = F1.a;
                    if (ygc.h(i6).p()) {
                        f = zg7.s1(i6).l4.r2.f();
                    } else {
                        f = zg7.s1(i6).l4.q2.f();
                    }
                    if (arrayList7.size() <= f && !xy9.j(d, arrayList7)) {
                        F1.o(arrayList7);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
