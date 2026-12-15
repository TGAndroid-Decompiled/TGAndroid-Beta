package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;
public final class du9 implements Runnable {
    public final byte a;
    public final Object b;

    public du9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fu9 fu9Var = (fu9) obj;
                fu9Var.K = null;
                if (fu9Var.R != null) {
                    fu9Var.L = true;
                    View view = fu9Var.T;
                    if (view != null) {
                        try {
                            view.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    et9 et9Var = fu9Var.R;
                    gu9 gu9Var = fu9Var.a;
                    yd2 yd2Var = gu9Var.E;
                    sd2 sd2Var = gu9Var.F;
                    et9Var.getClass();
                    if (yd2Var != null && sd2Var != null) {
                        sd2Var.x0(yd2Var, et9Var.b);
                        return;
                    }
                    return;
                } else if (fu9Var.N != null) {
                    fu9Var.L = true;
                    View view2 = fu9Var.T;
                    if (view2 != null) {
                        try {
                            view2.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    fu9Var.g(fu9Var.N, true);
                    fd6 fd6Var = fu9Var.J;
                    if (fd6Var != null) {
                        fd6Var.e(true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 1:
                mv9 mv9Var = (mv9) obj;
                if (mv9Var.h0 && mv9Var.l0() != mv9Var.l0) {
                    mv9Var.r0("on screen, settled after start", true);
                    return;
                }
                return;
            case 2:
                ((gl3) obj).invalidate();
                return;
            case 3:
                kd1 kd1Var = (kd1) obj;
                if (kd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kd1Var.getParent()).removeView(kd1Var);
                    return;
                }
                return;
            case 4:
                r rVar = (r) ((xl4) obj).b;
                rVar.s0 = true;
                cg4.b("RoundVideo camera flip first frame: elapsedMs=" + r.b(rVar));
                rVar.n(true);
                rVar.q();
                return;
            case 5:
                ((bz9) obj).a.C(false);
                return;
            case 6:
                ez9 ez9Var = ((dz9) obj).a;
                if (!ez9Var.w && ez9Var.V != null) {
                    cg4.b("[LivePlayer] stream asks to rejoin");
                    ez9Var.X = true;
                    ez9Var.n();
                    return;
                }
                return;
            case 7:
                lz9 lz9Var = ((jz9) obj).a;
                if (!lz9Var.w && lz9Var.O != null) {
                    cg4.b("[LivePlayer] stream asks to rejoin");
                    lz9Var.K();
                    return;
                }
                return;
            case 8:
                ug6 ug6Var = ((kz9) obj).a.Y;
                if (ug6Var != null) {
                    ug6Var.run();
                    return;
                }
                return;
            case 9:
                j0a j0aVar = ((g0a) obj).h;
                jn8 jn8Var = j0aVar.a;
                if (jn8Var != null) {
                    jn8Var.e();
                }
                i0a i0aVar = j0aVar.f;
                if (i0aVar != null) {
                    i0aVar.a();
                    return;
                }
                return;
            case 10:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.f0();
                return;
            case 11:
                ScreenCapturerAndroid.a((ScreenCapturerAndroid) obj);
                return;
            case 12:
                jk5 jk5Var = (jk5) obj;
                jk5Var.dismiss();
                v11.u(jk5Var.getContext(), ki6.M0(2131746260, null));
                return;
            case 13:
                a5a a5aVar = (a5a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = a5aVar.d;
                xf4.H(i).z(arrayList);
                xf4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    xf4.H(i);
                    if (xf4.O(((db7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((db7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    xf4.H(i);
                    if (!xf4.O(((db7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((db7) arrayList2.get(i3));
                    }
                }
                bm.f3(new hq9(a5aVar, arrayList3, arrayList4, (byte) 13));
                return;
            case 14:
                ((d5a) obj).invalidateSelf();
                return;
            case 15:
                ((o5a) obj).f.setVisibility(8);
                return;
            case 16:
                ((vl3) obj).q();
                return;
            case 17:
                v6a v6aVar = (v6a) obj;
                ArrayList arrayList5 = v6aVar.f;
                if (!arrayList5.isEmpty()) {
                    v6aVar.getMessagesController().Y3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    return;
                }
                return;
            case 18:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((c98) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 19:
                j7a j7aVar = (j7a) ((lv8) obj).b;
                j7aVar.R = true;
                j7aVar.O.invalidate();
                j7aVar.c.invalidate();
                return;
            case 20:
                ((m7a) obj).k();
                return;
            case 21:
                yd2 yd2Var2 = ((y7a) obj).n;
                if (yd2Var2 != null) {
                    yd2Var2.invalidate();
                    return;
                }
                return;
            case 22:
                d8a d8aVar = (d8a) obj;
                d8aVar.q = false;
                d8aVar.b.run();
                return;
            case 23:
                bm.S3(((f9a) obj).c, true, true);
                return;
            case 24:
                vjc vjcVar = ((dba) obj).Z1;
                if (vjcVar != null) {
                    vjcVar.O(true);
                    return;
                }
                return;
            case 25:
                ((waa) obj).a();
                return;
            case 26:
                ((wba) obj).f();
                return;
            case 27:
                new ut8(((wca) obj).d.L.f, 14, false).show();
                return;
            case 28:
                int i4 = ada.c0;
                new ut8(((ada) obj).L.f, 14, false).show();
                return;
            default:
                bm.H3(((ida) obj).i1);
                return;
        }
    }
}
