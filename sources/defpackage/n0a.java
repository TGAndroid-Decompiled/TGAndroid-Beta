package defpackage;

import android.location.Location;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class n0a implements Runnable {
    public final byte a;
    public final Object b;

    public n0a(Object obj, byte b) {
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
                y01.u(wg5Var.getContext(), ue6.M0(2131746335, null));
                return;
            case 1:
                v0a v0aVar = (v0a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = v0aVar.d;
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
                gl.d3(new sr9(v0aVar, arrayList3, arrayList4, (byte) 9));
                return;
            case 2:
                ((y0a) obj).invalidateSelf();
                return;
            case 3:
                ((k1a) obj).f.setVisibility(8);
                return;
            case 4:
                ((fk3) obj).p();
                return;
            case 5:
                r2a r2aVar = (r2a) obj;
                ArrayList arrayList5 = r2aVar.f;
                if (!arrayList5.isEmpty()) {
                    r2aVar.getMessagesController().X3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    return;
                }
                return;
            case 6:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((ki8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 7:
                f3a f3aVar = (f3a) ((jc9) obj).b;
                f3aVar.R = true;
                f3aVar.O.invalidate();
                return;
            case 8:
                ((i3a) obj).k();
                return;
            case 9:
                yc2 yc2Var = ((s3a) obj).n;
                if (yc2Var != null) {
                    yc2Var.invalidate();
                    return;
                }
                return;
            case 10:
                x3a x3aVar = (x3a) obj;
                x3aVar.q = false;
                x3aVar.b.run();
                return;
            case 11:
                gl.Q3(((z4a) obj).c, true, true);
                return;
            case 12:
                qec qecVar = ((x6a) obj).Z1;
                if (qecVar != null) {
                    qecVar.O(true);
                    return;
                }
                return;
            case 13:
                ((q6a) obj).a();
                return;
            case 14:
                ((r7a) obj).f();
                return;
            case 15:
                new op8(((r8a) obj).d.L.f, 14, false).show();
                return;
            case 16:
                int i4 = v8a.c0;
                new op8(((v8a) obj).L.f, 14, false).show();
                return;
            case 17:
                gl.F3(((d9a) obj).i1);
                return;
            case 18:
                gl.d3((maa) obj);
                return;
            case 19:
                ((f9b) obj).a(null);
                return;
            case 20:
                oca ocaVar = (oca) obj;
                ocaVar.getNotificationCenter().a(ocaVar, 139);
                ocaVar.getNotificationCenter().a(ocaVar, 141);
                ocaVar.getNotificationCenter().a(ocaVar, 140);
                ocaVar.getNotificationCenter().a(ocaVar, 145);
                ocaVar.getNotificationCenter().a(ocaVar, 146);
                ocaVar.getNotificationCenter().a(ocaVar, 147);
                ocaVar.getNotificationCenter().a(ocaVar, 137);
                ocaVar.getNotificationCenter().a(ocaVar, 136);
                ocaVar.getNotificationCenter().a(ocaVar, 143);
                ocaVar.getNotificationCenter().a(ocaVar, 144);
                return;
            case 21:
                dp dpVar = (dp) obj;
                kca kcaVar = (kca) dpVar.a;
                Location location = (Location) dpVar.f;
                if (location != null) {
                    kcaVar.V(location);
                } else {
                    kcaVar.R();
                }
                dpVar.c();
                return;
            case 22:
                ((SessionsActivity) obj).m0();
                return;
            case 23:
                ((pia) obj).b.R0(1);
                return;
            case 24:
                ((ix3) obj).setVisibility(8);
                return;
            case 25:
                rja rjaVar = (rja) obj;
                ix3[] ix3VarArr = rjaVar.a;
                if (rjaVar.b != 1) {
                    for (ix3 ix3Var : ix3VarArr) {
                        era eraVar = (era) ix3Var.e;
                        eraVar.setAlpha(1.0f);
                        eraVar.setScaleX(1.0f);
                        eraVar.setScaleY(1.0f);
                        ((era) ix3Var.f).setAlpha(0.0f);
                    }
                    rjaVar.F = false;
                    gl.e3(rjaVar.H, 4000L);
                    return;
                }
                rjaVar.F = !rjaVar.F;
                for (ix3 ix3Var2 : ix3VarArr) {
                    era eraVar2 = (era) ix3Var2.f;
                    ((era) ix3Var2.e).setPivotX(0.0f);
                    eraVar2.setPivotX(0.0f);
                    boolean z = rjaVar.F;
                    era eraVar3 = (era) ix3Var2.e;
                    if (z) {
                        eraVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        eraVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        eraVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        eraVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                }
                gl.e3(rjaVar.H, 4000L);
                return;
            case 26:
                foa foaVar = ((bla) obj).H;
                if (foaVar.F1) {
                    foaVar.l1(false);
                    return;
                }
                return;
            case 27:
                ((jma) obj).a.z1(false);
                return;
            case 28:
                e eVar = ((qma) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            default:
                ((n0a) obj).run();
                return;
        }
    }
}
