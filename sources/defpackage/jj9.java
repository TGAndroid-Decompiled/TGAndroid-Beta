package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;
public final class jj9 implements Runnable {
    public final byte a;
    public final Object b;

    public jj9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((kj9) obj).invalidate();
                return;
            case 1:
                o4f o4fVar = (o4f) obj;
                o4fVar.d = null;
                o4fVar.e = null;
                o4fVar.f = null;
                o4fVar.g = null;
                o4fVar.g(null);
                return;
            case 2:
                ((wk9) obj).invalidateSelf();
                return;
            case 3:
                ((dl9) obj).c();
                return;
            case 4:
                xn9 xn9Var = (xn9) obj;
                fp9 fp9Var = xn9Var.e;
                if (fp9Var == null || !fp9Var.G()) {
                    xn9Var.w.k0();
                    return;
                }
                return;
            case 5:
                View view = ((do9) obj).b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 6:
                View view2 = ((eo9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 7:
                ac2 ac2Var = ((fp9) obj).F;
                if (ac2Var != null) {
                    ac2Var.m();
                    return;
                }
                return;
            case 8:
                ep9 ep9Var = (ep9) obj;
                ep9Var.N = null;
                if (ep9Var.U != null) {
                    ep9Var.O = true;
                    View view3 = ep9Var.W;
                    if (view3 != null) {
                        try {
                            view3.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    eo9 eo9Var = ep9Var.U;
                    fp9 fp9Var2 = ep9Var.a;
                    hc2 hc2Var = fp9Var2.E;
                    ac2 ac2Var2 = fp9Var2.F;
                    eo9Var.getClass();
                    if (hc2Var != null && ac2Var2 != null) {
                        ac2Var2.k0(hc2Var, eo9Var.b);
                        return;
                    }
                    return;
                } else if (ep9Var.Q != null) {
                    ep9Var.O = true;
                    View view4 = ep9Var.W;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    ep9Var.g(ep9Var.Q, true);
                    x96 x96Var = ep9Var.M;
                    if (x96Var != null) {
                        x96Var.e(true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 9:
                fq9 fq9Var = (fq9) obj;
                if (fq9Var.k0 && fq9Var.l0() != fq9Var.o0) {
                    fq9Var.r0("on screen, settled after start", true);
                    return;
                }
                return;
            case 10:
                ((ek3) obj).invalidate();
                return;
            case 11:
                r9f r9fVar = ((r9f[]) obj)[0];
                if (r9fVar != null) {
                    r9fVar.b();
                    return;
                }
                return;
            case 12:
                yc1 yc1Var = (yc1) obj;
                if (yc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) yc1Var.getParent()).removeView(yc1Var);
                    return;
                }
                return;
            case 13:
                ((gu9) obj).a.C(false);
                return;
            case 14:
                iu9 iu9Var = (iu9) ((fx6) obj).b;
                if (!iu9Var.w && iu9Var.Y != null) {
                    qe4.b("[LivePlayer] stream asks to rejoin");
                    iu9Var.a0 = true;
                    iu9Var.n();
                    return;
                }
                return;
            case 15:
                ou9 ou9Var = (ou9) ((m59) obj).b;
                if (!ou9Var.w && ou9Var.R != null) {
                    qe4.b("[LivePlayer] stream asks to rejoin");
                    ou9Var.K();
                    return;
                }
                return;
            case 16:
                kd6 kd6Var = ((nu9) obj).a.b0;
                if (kd6Var != null) {
                    kd6Var.run();
                    return;
                }
                return;
            case 17:
                iv9 iv9Var = ((fv9) obj).h;
                vj8 vj8Var = iv9Var.a;
                if (vj8Var != null) {
                    vj8Var.e();
                }
                hv9 hv9Var = iv9Var.f;
                if (hv9Var != null) {
                    hv9Var.a();
                    return;
                }
                return;
            case 18:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.l0();
                return;
            case 19:
                ScreenCapturerAndroid.a((ScreenCapturerAndroid) obj);
                return;
            case 20:
                lh5 lh5Var = (lh5) obj;
                lh5Var.dismiss();
                j4h.u(lh5Var.getContext(), rf6.M0(2131746149, null));
                return;
            case 21:
                ((e0a) obj).invalidateSelf();
                return;
            case 22:
                ((n0a) obj).f.setVisibility(8);
                return;
            case 23:
                ((sk3) obj).p();
                return;
            case 24:
                t1a t1aVar = (t1a) obj;
                ArrayList arrayList = t1aVar.f;
                if (!arrayList.isEmpty()) {
                    t1aVar.getMessagesController().c4(arrayList, null, null, false, 0);
                    arrayList.clear();
                    return;
                }
                return;
            case 25:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((j68) obj).c;
                Runnable runnable = secretMediaViewer.q0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.q0 = null;
                    return;
                }
                return;
            case 26:
                i2a i2aVar = (i2a) ((g88) obj).b;
                i2aVar.U = true;
                i2aVar.R.invalidate();
                i2aVar.c.invalidate();
                return;
            case 27:
                ((l2a) obj).k();
                return;
            case 28:
                hc2 hc2Var2 = ((y2a) obj).n;
                if (hc2Var2 != null) {
                    hc2Var2.invalidate();
                    return;
                }
                return;
            default:
                d3a d3aVar = (d3a) obj;
                d3aVar.q = false;
                d3aVar.b.run();
                return;
        }
    }
}
