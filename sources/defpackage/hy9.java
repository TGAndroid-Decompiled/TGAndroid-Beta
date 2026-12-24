package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;
public final class hy9 implements Runnable {
    public final byte a;
    public final Object b;

    public hy9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((iy9) obj).invalidateSelf();
                return;
            case 1:
                ((py9) obj).c();
                return;
            case 2:
                l1a l1aVar = (l1a) obj;
                t2a t2aVar = l1aVar.e;
                if (t2aVar == null || !t2aVar.G()) {
                    l1aVar.w.k0();
                    return;
                }
                return;
            case 3:
                View view = ((r1a) obj).b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 4:
                View view2 = ((s1a) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 5:
                xf2 xf2Var = ((t2a) obj).F;
                if (xf2Var != null) {
                    xf2Var.j();
                    return;
                }
                return;
            case 6:
                s2a s2aVar = (s2a) obj;
                s2aVar.N = null;
                if (s2aVar.U != null) {
                    s2aVar.O = true;
                    View view3 = s2aVar.W;
                    if (view3 != null) {
                        try {
                            view3.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    s1a s1aVar = s2aVar.U;
                    t2a t2aVar2 = s2aVar.a;
                    eg2 eg2Var = t2aVar2.E;
                    xf2 xf2Var2 = t2aVar2.F;
                    s1aVar.getClass();
                    if (eg2Var != null && xf2Var2 != null) {
                        xf2Var2.j0(eg2Var, s1aVar.b);
                        return;
                    }
                    return;
                } else if (s2aVar.Q != null) {
                    s2aVar.O = true;
                    View view4 = s2aVar.W;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    s2aVar.g(s2aVar.Q, true);
                    sj6 sj6Var = s2aVar.M;
                    if (sj6Var != null) {
                        sj6Var.e(true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 7:
                z3a z3aVar = (z3a) obj;
                if (z3aVar.k0 && z3aVar.l0() != z3aVar.o0) {
                    z3aVar.r0("on screen, settled after start", true);
                    return;
                }
                return;
            case 8:
                ((yo3) obj).invalidate();
                return;
            case 9:
                ync yncVar = ((ync[]) obj)[0];
                if (yncVar != null) {
                    yncVar.b();
                    return;
                }
                return;
            case 10:
                bf1 bf1Var = (bf1) obj;
                if (bf1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) bf1Var.getParent()).removeView(bf1Var);
                    return;
                }
                return;
            case 11:
                ((b8a) obj).a.C(false);
                return;
            case 12:
                e8a e8aVar = ((d8a) obj).a;
                if (!e8aVar.w && e8aVar.Y != null) {
                    tk4.b("[LivePlayer] stream asks to rejoin");
                    e8aVar.a0 = true;
                    e8aVar.n();
                    return;
                }
                return;
            case 13:
                l8a l8aVar = ((j8a) obj).a;
                if (!l8aVar.w && l8aVar.R != null) {
                    tk4.b("[LivePlayer] stream asks to rejoin");
                    l8aVar.K();
                    return;
                }
                return;
            case 14:
                hn6 hn6Var = ((k8a) obj).a.b0;
                if (hn6Var != null) {
                    hn6Var.run();
                    return;
                }
                return;
            case 15:
                j9a j9aVar = ((g9a) obj).h;
                lv8 lv8Var = j9aVar.a;
                if (lv8Var != null) {
                    lv8Var.e();
                }
                i9a i9aVar = j9aVar.f;
                if (i9aVar != null) {
                    i9aVar.a();
                    return;
                }
                return;
            case 16:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.l0();
                return;
            case 17:
                ScreenCapturerAndroid.a((ScreenCapturerAndroid) obj);
                return;
            case 18:
                iq5 iq5Var = (iq5) obj;
                iq5Var.dismiss();
                m31.u(iq5Var.getContext(), xo6.M0(2131746179, null));
                return;
            case 19:
                ((jea) obj).invalidateSelf();
                return;
            case 20:
                ((uea) obj).f.setVisibility(8);
                return;
            case 21:
                ((np3) obj).q();
                return;
            case 22:
                bga bgaVar = (bga) obj;
                ArrayList arrayList = bgaVar.f;
                if (!arrayList.isEmpty()) {
                    bgaVar.getMessagesController().c4(arrayList, null, null, false, 0);
                    arrayList.clear();
                    return;
                }
                return;
            case 23:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((fh8) obj).c;
                Runnable runnable = secretMediaViewer.q0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.q0 = null;
                    return;
                }
                return;
            case 24:
                pga pgaVar = (pga) ((dw8) obj).b;
                pgaVar.U = true;
                pgaVar.R.invalidate();
                pgaVar.c.invalidate();
                return;
            case 25:
                ((sga) obj).k();
                return;
            case 26:
                eg2 eg2Var2 = ((gha) obj).n;
                if (eg2Var2 != null) {
                    eg2Var2.invalidate();
                    return;
                }
                return;
            case 27:
                lha lhaVar = (lha) obj;
                lhaVar.q = false;
                lhaVar.b.run();
                return;
            case 28:
                cn.T3(((pia) obj).c, true, true);
                return;
            default:
                suc sucVar = ((nka) obj).c2;
                if (sucVar != null) {
                    sucVar.O(true);
                    return;
                }
                return;
        }
    }
}
