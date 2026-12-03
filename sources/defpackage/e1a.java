package defpackage;

import android.location.Location;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class e1a implements Runnable {
    public final byte a;
    public final Object b;

    public e1a(Object obj, byte b) {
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
                k1a k1aVar = (k1a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i2 = k1aVar.d;
                pe4.H(i2).z(arrayList);
                pe4.H(i2).R(arrayList2);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    pe4.H(i2);
                    if (pe4.O(((s87) arrayList.get(i3)).k, false, true).exists()) {
                        arrayList3.add((s87) arrayList.get(i3));
                    }
                }
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    pe4.H(i2);
                    if (!pe4.O(((s87) arrayList2.get(i4)).k, false, true).exists()) {
                        arrayList4.add((s87) arrayList2.get(i4));
                    }
                }
                ol.d3(new hs9(k1aVar, arrayList3, arrayList4, (byte) 9));
                return;
            case 1:
                ((n1a) obj).invalidateSelf();
                return;
            case 2:
                ((z1a) obj).f.setVisibility(8);
                return;
            case 3:
                ((yk3) obj).p();
                return;
            case 4:
                g3a g3aVar = (g3a) obj;
                ArrayList arrayList5 = g3aVar.f;
                if (!arrayList5.isEmpty()) {
                    g3aVar.getMessagesController().W3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    return;
                }
                return;
            case 5:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((zi8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 6:
                u3a u3aVar = (u3a) ((xt8) obj).b;
                u3aVar.R = true;
                u3aVar.O.invalidate();
                u3aVar.c.invalidate();
                return;
            case 7:
                ((x3a) obj).k();
                return;
            case 8:
                ld2 ld2Var = ((h4a) obj).n;
                if (ld2Var != null) {
                    ld2Var.invalidate();
                    return;
                }
                return;
            case 9:
                m4a m4aVar = (m4a) obj;
                m4aVar.q = false;
                m4aVar.b.run();
                return;
            case 10:
                ol.Q3(((o5a) obj).c, true, true);
                return;
            case 11:
                kfc kfcVar = ((m7a) obj).Z1;
                if (kfcVar != null) {
                    kfcVar.O(true);
                    return;
                }
                return;
            case 12:
                ((f7a) obj).a();
                return;
            case 13:
                ((f8a) obj).f();
                return;
            case 14:
                new cq8(((f9a) obj).d.L.f, 14, false).show();
                return;
            case 15:
                int i5 = j9a.c0;
                new cq8(((j9a) obj).L.f, 14, false).show();
                return;
            case 16:
                ol.F3(((r9a) obj).i1);
                return;
            case 17:
                ol.d3((aba) obj);
                return;
            case 18:
                ((x9b) obj).a(null);
                return;
            case 19:
                cda cdaVar = (cda) obj;
                cdaVar.getNotificationCenter().a(cdaVar, 139);
                cdaVar.getNotificationCenter().a(cdaVar, 141);
                cdaVar.getNotificationCenter().a(cdaVar, 140);
                cdaVar.getNotificationCenter().a(cdaVar, 145);
                cdaVar.getNotificationCenter().a(cdaVar, 146);
                cdaVar.getNotificationCenter().a(cdaVar, 147);
                cdaVar.getNotificationCenter().a(cdaVar, 137);
                cdaVar.getNotificationCenter().a(cdaVar, 136);
                cdaVar.getNotificationCenter().a(cdaVar, 143);
                cdaVar.getNotificationCenter().a(cdaVar, 144);
                return;
            case 20:
                qp qpVar = (qp) obj;
                yca ycaVar = (yca) qpVar.a;
                Location location = (Location) qpVar.f;
                if (location != null) {
                    ycaVar.N(location);
                } else {
                    ycaVar.E();
                }
                qpVar.c();
                return;
            case 21:
                ((SessionsActivity) obj).m0();
                return;
            case 22:
                ((eja) obj).b.R0(1);
                return;
            case 23:
                ((cy3) obj).setVisibility(8);
                return;
            case 24:
                gka gkaVar = (gka) obj;
                cy3[] cy3VarArr = gkaVar.a;
                if (gkaVar.b != 1) {
                    for (cy3 cy3Var : cy3VarArr) {
                        tra traVar = (tra) cy3Var.e;
                        traVar.setAlpha(1.0f);
                        traVar.setScaleX(1.0f);
                        traVar.setScaleY(1.0f);
                        ((tra) cy3Var.f).setAlpha(0.0f);
                    }
                    gkaVar.F = false;
                    ol.e3(gkaVar.H, 4000L);
                    return;
                }
                gkaVar.F = !gkaVar.F;
                int length = cy3VarArr.length;
                while (i < length) {
                    cy3 cy3Var2 = cy3VarArr[i];
                    tra traVar2 = (tra) cy3Var2.f;
                    ((tra) cy3Var2.e).setPivotX(0.0f);
                    traVar2.setPivotX(0.0f);
                    boolean z = gkaVar.F;
                    tra traVar3 = (tra) cy3Var2.e;
                    if (z) {
                        traVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        traVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        traVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        traVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                ol.e3(gkaVar.H, 4000L);
                return;
            case 25:
                toa toaVar = ((pla) obj).H;
                if (toaVar.F1) {
                    toaVar.l1(false);
                    return;
                }
                return;
            case 26:
                ((xma) obj).a.z1(false);
                return;
            case 27:
                e eVar = ((ena) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 28:
                ((e1a) obj).run();
                return;
            default:
                doa doaVar = (doa) obj;
                ArrayList arrayList6 = doaVar.f;
                if (doaVar.h) {
                    doaVar.h = false;
                    ArrayList arrayList7 = new ArrayList();
                    while (i < arrayList6.size()) {
                        if (((vy9) arrayList6.get(i)).b) {
                            arrayList7.add(Long.valueOf(((vy9) arrayList6.get(i)).a));
                        }
                        i++;
                    }
                    wy9 F1 = doaVar.y.y1.getMessagesController().F1();
                    ArrayList d = wy9.d(F1.j);
                    int i6 = F1.a;
                    if (xgc.h(i6).p()) {
                        f = yg7.s1(i6).l4.s2.f();
                    } else {
                        f = yg7.s1(i6).l4.r2.f();
                    }
                    if (arrayList7.size() <= f && !wy9.j(d, arrayList7)) {
                        F1.o(arrayList7);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
