package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;
public final class jv9 implements Runnable {
    public final byte a;
    public final Object b;

    public jv9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                kv9 kv9Var = (kv9) obj;
                if (kv9Var.h0 && kv9Var.l0() != kv9Var.l0) {
                    kv9Var.r0("on screen, settled after start", true);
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
                r rVar = (r) ((xl4) obj).b;
                rVar.s0 = true;
                cg4.b("RoundVideo camera flip first frame: elapsedMs=" + r.b(rVar));
                rVar.n(true);
                rVar.q();
                return;
            case 4:
                ((zy9) obj).a.C(false);
                return;
            case 5:
                cz9 cz9Var = ((bz9) obj).a;
                if (!cz9Var.w && cz9Var.V != null) {
                    cg4.b("[LivePlayer] stream asks to rejoin");
                    cz9Var.X = true;
                    cz9Var.n();
                    return;
                }
                return;
            case 6:
                jz9 jz9Var = ((hz9) obj).a;
                if (!jz9Var.w && jz9Var.O != null) {
                    cg4.b("[LivePlayer] stream asks to rejoin");
                    jz9Var.K();
                    return;
                }
                return;
            case 7:
                sg6 sg6Var = ((iz9) obj).a.Y;
                if (sg6Var != null) {
                    sg6Var.run();
                    return;
                }
                return;
            case 8:
                h0a h0aVar = ((e0a) obj).h;
                hn8 hn8Var = h0aVar.a;
                if (hn8Var != null) {
                    hn8Var.e();
                }
                g0a g0aVar = h0aVar.f;
                if (g0aVar != null) {
                    g0aVar.a();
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
                hk5 hk5Var = (hk5) obj;
                hk5Var.dismiss();
                v11.u(hk5Var.getContext(), ii6.M0(2131746260, null));
                return;
            case 12:
                y4a y4aVar = (y4a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = y4aVar.d;
                xf4.H(i).z(arrayList);
                xf4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    xf4.H(i);
                    if (xf4.O(((bb7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((bb7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    xf4.H(i);
                    if (!xf4.O(((bb7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((bb7) arrayList2.get(i3));
                    }
                }
                bm.f3(new fq9(y4aVar, arrayList3, arrayList4, (byte) 13));
                return;
            case 13:
                ((b5a) obj).invalidateSelf();
                return;
            case 14:
                ((m5a) obj).f.setVisibility(8);
                return;
            case 15:
                ((vl3) obj).q();
                return;
            case 16:
                t6a t6aVar = (t6a) obj;
                ArrayList arrayList5 = t6aVar.f;
                if (!arrayList5.isEmpty()) {
                    t6aVar.getMessagesController().Y3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    return;
                }
                return;
            case 17:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((a98) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 18:
                h7a h7aVar = (h7a) ((jv8) obj).b;
                h7aVar.R = true;
                h7aVar.O.invalidate();
                h7aVar.c.invalidate();
                return;
            case 19:
                ((k7a) obj).k();
                return;
            case 20:
                yd2 yd2Var = ((w7a) obj).n;
                if (yd2Var != null) {
                    yd2Var.invalidate();
                    return;
                }
                return;
            case 21:
                b8a b8aVar = (b8a) obj;
                b8aVar.q = false;
                b8aVar.b.run();
                return;
            case 22:
                bm.S3(((d9a) obj).c, true, true);
                return;
            case 23:
                tjc tjcVar = ((bba) obj).Z1;
                if (tjcVar != null) {
                    tjcVar.O(true);
                    return;
                }
                return;
            case 24:
                ((uaa) obj).a();
                return;
            case 25:
                ((uba) obj).f();
                return;
            case 26:
                new st8(((uca) obj).d.L.f, 14, false).show();
                return;
            case 27:
                int i4 = yca.c0;
                new st8(((yca) obj).L.f, 14, false).show();
                return;
            case 28:
                bm.H3(((gda) obj).i1);
                return;
            default:
                bm.f3((pea) obj);
                return;
        }
    }
}
