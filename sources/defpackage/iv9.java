package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;
public final class iv9 implements Runnable {
    public final byte a;
    public final Object b;

    public iv9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jv9 jv9Var = (jv9) obj;
                if (jv9Var.h0 && jv9Var.l0() != jv9Var.l0) {
                    jv9Var.r0("on screen, settled after start", true);
                    return;
                }
                return;
            case 1:
                ((gl3) obj).invalidate();
                return;
            case 2:
                kd1 kd1Var = (kd1) obj;
                if (kd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kd1Var.getParent()).removeView(kd1Var);
                    return;
                }
                return;
            case 3:
                r rVar = (r) ((wl4) obj).b;
                rVar.s0 = true;
                bg4.b("RoundVideo camera flip first frame: elapsedMs=" + r.b(rVar));
                rVar.n(true);
                rVar.q();
                return;
            case 4:
                ((yy9) obj).a.C(false);
                return;
            case 5:
                bz9 bz9Var = ((az9) obj).a;
                if (!bz9Var.w && bz9Var.V != null) {
                    bg4.b("[LivePlayer] stream asks to rejoin");
                    bz9Var.X = true;
                    bz9Var.n();
                    return;
                }
                return;
            case 6:
                iz9 iz9Var = ((gz9) obj).a;
                if (!iz9Var.w && iz9Var.O != null) {
                    bg4.b("[LivePlayer] stream asks to rejoin");
                    iz9Var.K();
                    return;
                }
                return;
            case 7:
                rg6 rg6Var = ((hz9) obj).a.Y;
                if (rg6Var != null) {
                    rg6Var.run();
                    return;
                }
                return;
            case 8:
                g0a g0aVar = ((d0a) obj).h;
                gn8 gn8Var = g0aVar.a;
                if (gn8Var != null) {
                    gn8Var.e();
                }
                f0a f0aVar = g0aVar.f;
                if (f0aVar != null) {
                    f0aVar.a();
                    return;
                }
                return;
            case 9:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.f0();
                return;
            case 10:
                ScreenCapturerAndroid.a((ScreenCapturerAndroid) obj);
                return;
            case 11:
                gk5 gk5Var = (gk5) obj;
                gk5Var.dismiss();
                v11.u(gk5Var.getContext(), hi6.M0(2131746260, null));
                return;
            case 12:
                x4a x4aVar = (x4a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = x4aVar.d;
                wf4.H(i).z(arrayList);
                wf4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wf4.H(i);
                    if (wf4.O(((ab7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((ab7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    wf4.H(i);
                    if (!wf4.O(((ab7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((ab7) arrayList2.get(i3));
                    }
                }
                bm.f3(new eq9(x4aVar, arrayList3, arrayList4, (byte) 13));
                return;
            case 13:
                ((a5a) obj).invalidateSelf();
                return;
            case 14:
                ((l5a) obj).f.setVisibility(8);
                return;
            case 15:
                ((vl3) obj).q();
                return;
            case 16:
                s6a s6aVar = (s6a) obj;
                ArrayList arrayList5 = s6aVar.f;
                if (!arrayList5.isEmpty()) {
                    s6aVar.getMessagesController().Y3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    return;
                }
                return;
            case 17:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((z88) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 18:
                g7a g7aVar = (g7a) ((iv8) obj).b;
                g7aVar.R = true;
                g7aVar.O.invalidate();
                g7aVar.c.invalidate();
                return;
            case 19:
                ((j7a) obj).k();
                return;
            case 20:
                yd2 yd2Var = ((v7a) obj).n;
                if (yd2Var != null) {
                    yd2Var.invalidate();
                    return;
                }
                return;
            case 21:
                a8a a8aVar = (a8a) obj;
                a8aVar.q = false;
                a8aVar.b.run();
                return;
            case 22:
                bm.S3(((c9a) obj).c, true, true);
                return;
            case 23:
                rjc rjcVar = ((aba) obj).Z1;
                if (rjcVar != null) {
                    rjcVar.O(true);
                    return;
                }
                return;
            case 24:
                ((taa) obj).a();
                return;
            case 25:
                ((tba) obj).f();
                return;
            case 26:
                new rt8(((tca) obj).d.L.f, 14, false).show();
                return;
            case 27:
                int i4 = xca.c0;
                new rt8(((xca) obj).L.f, 14, false).show();
                return;
            case 28:
                bm.H3(((fda) obj).i1);
                return;
            default:
                bm.f3((oea) obj);
                return;
        }
    }
}
