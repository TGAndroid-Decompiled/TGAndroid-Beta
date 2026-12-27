package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;
public final class ay9 implements Runnable {
    public final byte a;
    public final Object b;

    public ay9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((by9) obj).invalidateSelf();
                return;
            case 1:
                ((iy9) obj).c();
                return;
            case 2:
                e1a e1aVar = (e1a) obj;
                m2a m2aVar = e1aVar.e;
                if (m2aVar == null || !m2aVar.G()) {
                    e1aVar.w.k0();
                    return;
                }
                return;
            case 3:
                View view = ((k1a) obj).b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 4:
                View view2 = ((l1a) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 5:
                pf2 pf2Var = ((m2a) obj).F;
                if (pf2Var != null) {
                    pf2Var.j();
                    return;
                }
                return;
            case 6:
                l2a l2aVar = (l2a) obj;
                l2aVar.N = null;
                if (l2aVar.U != null) {
                    l2aVar.O = true;
                    View view3 = l2aVar.W;
                    if (view3 != null) {
                        try {
                            view3.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    l1a l1aVar = l2aVar.U;
                    m2a m2aVar2 = l2aVar.a;
                    wf2 wf2Var = m2aVar2.E;
                    pf2 pf2Var2 = m2aVar2.F;
                    l1aVar.getClass();
                    if (wf2Var != null && pf2Var2 != null) {
                        pf2Var2.l0(wf2Var, l1aVar.b);
                        return;
                    }
                    return;
                } else if (l2aVar.Q != null) {
                    l2aVar.O = true;
                    View view4 = l2aVar.W;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    l2aVar.g(l2aVar.Q, true);
                    mj6 mj6Var = l2aVar.M;
                    if (mj6Var != null) {
                        mj6Var.e(true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 7:
                s3a s3aVar = (s3a) obj;
                if (s3aVar.k0 && s3aVar.l0() != s3aVar.o0) {
                    s3aVar.r0("on screen, settled after start", true);
                    return;
                }
                return;
            case 8:
                ((ro3) obj).invalidate();
                return;
            case 9:
                c7e c7eVar = ((c7e[]) obj)[0];
                if (c7eVar != null) {
                    c7eVar.b();
                    return;
                }
                return;
            case 10:
                ve1 ve1Var = (ve1) obj;
                if (ve1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ve1Var.getParent()).removeView(ve1Var);
                    return;
                }
                return;
            case 11:
                ((u7a) obj).a.C(false);
                return;
            case 12:
                x7a x7aVar = ((w7a) obj).a;
                if (!x7aVar.w && x7aVar.Y != null) {
                    mk4.b("[LivePlayer] stream asks to rejoin");
                    x7aVar.a0 = true;
                    x7aVar.n();
                    return;
                }
                return;
            case 13:
                e8a e8aVar = ((c8a) obj).a;
                if (!e8aVar.w && e8aVar.R != null) {
                    mk4.b("[LivePlayer] stream asks to rejoin");
                    e8aVar.K();
                    return;
                }
                return;
            case 14:
                an6 an6Var = ((d8a) obj).a.b0;
                if (an6Var != null) {
                    an6Var.run();
                    return;
                }
                return;
            case 15:
                c9a c9aVar = ((z8a) obj).h;
                hv8 hv8Var = c9aVar.a;
                if (hv8Var != null) {
                    hv8Var.e();
                }
                b9a b9aVar = c9aVar.f;
                if (b9aVar != null) {
                    b9aVar.a();
                    return;
                }
                return;
            case 16:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.m0();
                return;
            case 17:
                ScreenCapturerAndroid.a((ScreenCapturerAndroid) obj);
                return;
            case 18:
                zp5 zp5Var = (zp5) obj;
                zp5Var.dismiss();
                g31.u(zp5Var.getContext(), qo6.M0(2131746182, null));
                return;
            case 19:
                ((bea) obj).invalidateSelf();
                return;
            case 20:
                ((mea) obj).f.setVisibility(8);
                return;
            case 21:
                ((gp3) obj).q();
                return;
            case 22:
                tfa tfaVar = (tfa) obj;
                ArrayList arrayList = tfaVar.f;
                if (!arrayList.isEmpty()) {
                    tfaVar.getMessagesController().e4(arrayList, null, null, false, 0);
                    arrayList.clear();
                    return;
                }
                return;
            case 23:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((ah8) obj).c;
                Runnable runnable = secretMediaViewer.q0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.q0 = null;
                    return;
                }
                return;
            case 24:
                iga igaVar = (iga) ((c89) obj).b;
                igaVar.U = true;
                igaVar.R.invalidate();
                igaVar.c.invalidate();
                return;
            case 25:
                ((lga) obj).k();
                return;
            case 26:
                wf2 wf2Var2 = ((yga) obj).n;
                if (wf2Var2 != null) {
                    wf2Var2.invalidate();
                    return;
                }
                return;
            case 27:
                dha dhaVar = (dha) obj;
                dhaVar.q = false;
                dhaVar.b.run();
                return;
            case 28:
                an.U3(((hia) obj).c, true, true);
                return;
            default:
                wde wdeVar = ((gka) obj).c2;
                if (wdeVar != null) {
                    wdeVar.O(true);
                    return;
                }
                return;
        }
    }
}
