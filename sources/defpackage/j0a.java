package defpackage;

import android.location.Location;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class j0a implements Runnable {
    public final byte a;
    public final Object b;

    public j0a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wg5 wg5Var = (wg5) obj;
                wg5Var.dismiss();
                y01.u(wg5Var.getContext(), ue6.M0(2131746337, null));
                return;
            case 1:
                r0a r0aVar = (r0a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = r0aVar.d;
                ud4.H(i).z(arrayList);
                ud4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ud4.H(i);
                    if (ud4.O(((z77) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((z77) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ud4.H(i);
                    if (!ud4.O(((z77) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((z77) arrayList2.get(i3));
                    }
                }
                gl.d3(new ls9(r0aVar, arrayList3, arrayList4, (byte) 8));
                return;
            case 2:
                ((u0a) obj).invalidateSelf();
                return;
            case 3:
                ((g1a) obj).f.setVisibility(8);
                return;
            case 4:
                ((fk3) obj).p();
                return;
            case 5:
                n2a n2aVar = (n2a) obj;
                ArrayList arrayList5 = n2aVar.f;
                if (!arrayList5.isEmpty()) {
                    n2aVar.getMessagesController().X3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    return;
                }
                return;
            case 6:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((gi8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 7:
                b3a b3aVar = (b3a) ((fc9) obj).b;
                b3aVar.R = true;
                b3aVar.O.invalidate();
                return;
            case 8:
                ((e3a) obj).k();
                return;
            case 9:
                yc2 yc2Var = ((o3a) obj).n;
                if (yc2Var != null) {
                    yc2Var.invalidate();
                    return;
                }
                return;
            case 10:
                t3a t3aVar = (t3a) obj;
                t3aVar.q = false;
                t3aVar.b.run();
                return;
            case 11:
                gl.Q3(((v4a) obj).c, true, true);
                return;
            case 12:
                lec lecVar = ((t6a) obj).Z1;
                if (lecVar != null) {
                    lecVar.O(true);
                    return;
                }
                return;
            case 13:
                ((m6a) obj).a();
                return;
            case 14:
                ((n7a) obj).f();
                return;
            case 15:
                new kp8(((n8a) obj).d.L.f, 14, false).show();
                return;
            case 16:
                int i4 = r8a.c0;
                new kp8(((r8a) obj).L.f, 14, false).show();
                return;
            case 17:
                gl.F3(((z8a) obj).i1);
                return;
            case 18:
                gl.d3((iaa) obj);
                return;
            case 19:
                ((b9b) obj).a(null);
                return;
            case 20:
                kca kcaVar = (kca) obj;
                kcaVar.getNotificationCenter().a(kcaVar, 139);
                kcaVar.getNotificationCenter().a(kcaVar, 141);
                kcaVar.getNotificationCenter().a(kcaVar, 140);
                kcaVar.getNotificationCenter().a(kcaVar, 145);
                kcaVar.getNotificationCenter().a(kcaVar, 146);
                kcaVar.getNotificationCenter().a(kcaVar, 147);
                kcaVar.getNotificationCenter().a(kcaVar, 137);
                kcaVar.getNotificationCenter().a(kcaVar, 136);
                kcaVar.getNotificationCenter().a(kcaVar, 143);
                kcaVar.getNotificationCenter().a(kcaVar, 144);
                return;
            case 21:
                dp dpVar = (dp) obj;
                gca gcaVar = (gca) dpVar.a;
                Location location = (Location) dpVar.f;
                if (location != null) {
                    gcaVar.V(location);
                } else {
                    gcaVar.R();
                }
                dpVar.c();
                return;
            case 22:
                ((SessionsActivity) obj).l0();
                return;
            case 23:
                ((lia) obj).b.R0(1);
                return;
            case 24:
                ((ix3) obj).setVisibility(8);
                return;
            case 25:
                nja njaVar = (nja) obj;
                ix3[] ix3VarArr = njaVar.a;
                if (njaVar.b != 1) {
                    for (ix3 ix3Var : ix3VarArr) {
                        ara araVar = (ara) ix3Var.e;
                        araVar.setAlpha(1.0f);
                        araVar.setScaleX(1.0f);
                        araVar.setScaleY(1.0f);
                        ((ara) ix3Var.f).setAlpha(0.0f);
                    }
                    njaVar.F = false;
                    gl.e3(njaVar.H, 4000L);
                    return;
                }
                njaVar.F = !njaVar.F;
                for (ix3 ix3Var2 : ix3VarArr) {
                    ara araVar2 = (ara) ix3Var2.f;
                    ((ara) ix3Var2.e).setPivotX(0.0f);
                    araVar2.setPivotX(0.0f);
                    boolean z = njaVar.F;
                    ara araVar3 = (ara) ix3Var2.e;
                    if (z) {
                        araVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        araVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        araVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        araVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                }
                gl.e3(njaVar.H, 4000L);
                return;
            case 26:
                coa coaVar = ((xka) obj).H;
                if (coaVar.F1) {
                    coaVar.l1(false);
                    return;
                }
                return;
            case 27:
                ((gma) obj).a.z1(false);
                return;
            case 28:
                e eVar = ((nma) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            default:
                ((j0a) obj).run();
                return;
        }
    }
}
