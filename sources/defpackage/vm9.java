package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;
public final class vm9 implements Runnable {
    public final byte a;
    public final Object b;

    public vm9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nm.J3(((xm9) obj).Y1.d);
                return;
            case 1:
                ((dn9) obj).invalidate();
                return;
            case 2:
                rse rseVar = (rse) obj;
                rseVar.d = null;
                rseVar.e = null;
                rseVar.f = null;
                rseVar.g = null;
                rseVar.g(null);
                return;
            case 3:
                ((uo9) obj).invalidateSelf();
                return;
            case 4:
                ((bp9) obj).c();
                return;
            case 5:
                xr9 xr9Var = (xr9) obj;
                ft9 ft9Var = xr9Var.e;
                if (ft9Var == null || !ft9Var.G()) {
                    xr9Var.w.k0();
                    return;
                }
                return;
            case 6:
                View view = ((ds9) obj).b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 7:
                View view2 = ((es9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 8:
                hd2 hd2Var = ((ft9) obj).F;
                if (hd2Var != null) {
                    hd2Var.n();
                    return;
                }
                return;
            case 9:
                et9 et9Var = (et9) obj;
                et9Var.N = null;
                if (et9Var.U != null) {
                    et9Var.O = true;
                    View view3 = et9Var.W;
                    if (view3 != null) {
                        try {
                            view3.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    es9 es9Var = et9Var.U;
                    ft9 ft9Var2 = et9Var.a;
                    od2 od2Var = ft9Var2.E;
                    hd2 hd2Var2 = ft9Var2.F;
                    es9Var.getClass();
                    if (od2Var != null && hd2Var2 != null) {
                        hd2Var2.k0(od2Var, es9Var.b);
                        return;
                    }
                    return;
                } else if (et9Var.Q != null) {
                    et9Var.O = true;
                    View view4 = et9Var.W;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    et9Var.g(et9Var.Q, true);
                    hd6 hd6Var = et9Var.M;
                    if (hd6Var != null) {
                        hd6Var.e(true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 10:
                ku9 ku9Var = (ku9) obj;
                if (ku9Var.k0 && ku9Var.l0() != ku9Var.o0) {
                    ku9Var.r0("on screen, settled after start", true);
                    return;
                }
                return;
            case 11:
                ((tl3) obj).invalidate();
                return;
            case 12:
                eye eyeVar = ((eye[]) obj)[0];
                if (eyeVar != null) {
                    eyeVar.b();
                    return;
                }
                return;
            case 13:
                md1 md1Var = (md1) obj;
                if (md1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) md1Var.getParent()).removeView(md1Var);
                    return;
                }
                return;
            case 14:
                ((ly9) obj).a.C(false);
                return;
            case 15:
                ny9 ny9Var = (ny9) ((f98) obj).b;
                if (!ny9Var.w && ny9Var.Y != null) {
                    tg4.b("[LivePlayer] stream asks to rejoin");
                    ny9Var.a0 = true;
                    ny9Var.n();
                    return;
                }
                return;
            case 16:
                ty9 ty9Var = (ty9) ((q19) obj).b;
                if (!ty9Var.w && ty9Var.R != null) {
                    tg4.b("[LivePlayer] stream asks to rejoin");
                    ty9Var.K();
                    return;
                }
                return;
            case 17:
                ug6 ug6Var = ((sy9) obj).a.b0;
                if (ug6Var != null) {
                    ug6Var.run();
                    return;
                }
                return;
            case 18:
                oz9 oz9Var = ((lz9) obj).h;
                xm8 xm8Var = oz9Var.a;
                if (xm8Var != null) {
                    xm8Var.e();
                }
                nz9 nz9Var = oz9Var.f;
                if (nz9Var != null) {
                    nz9Var.a();
                    return;
                }
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.m0();
                return;
            case 20:
                ScreenCapturerAndroid.a((ScreenCapturerAndroid) obj);
                return;
            case 21:
                lk5 lk5Var = (lk5) obj;
                lk5Var.dismiss();
                e21.u(lk5Var.getContext(), ki6.M0(2131746182, null));
                return;
            case 22:
                ((h4a) obj).invalidateSelf();
                return;
            case 23:
                ((r4a) obj).f.setVisibility(8);
                return;
            case 24:
                ((hm3) obj).r();
                return;
            case 25:
                y5a y5aVar = (y5a) obj;
                ArrayList arrayList = y5aVar.f;
                if (!arrayList.isEmpty()) {
                    y5aVar.getMessagesController().e4(arrayList, null, null, false, 0);
                    arrayList.clear();
                    return;
                }
                return;
            case 26:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((e98) obj).c;
                Runnable runnable = secretMediaViewer.q0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.q0 = null;
                    return;
                }
                return;
            case 27:
                n6a n6aVar = (n6a) ((p77) obj).b;
                n6aVar.U = true;
                n6aVar.R.invalidate();
                n6aVar.c.invalidate();
                return;
            case 28:
                ((q6a) obj).k();
                return;
            default:
                od2 od2Var2 = ((d7a) obj).n;
                if (od2Var2 != null) {
                    od2Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
