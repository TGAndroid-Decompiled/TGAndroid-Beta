package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class hvb {
    public float b;
    public dxa d;
    public ImageReceiver e;
    public mm8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static fvb b(exa exaVar) {
        if (exaVar == null) {
            return null;
        }
        vg0 imageView = exaVar.getImageView();
        fvb fvbVar = new fvb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = fvbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        fvbVar.d = new dxa(imageView.getContext(), null, false, 2131231625, exaVar.H);
        fvbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return fvbVar;
    }

    public static gvb c(wm3 wm3Var) {
        if (wm3Var != null) {
            ImageReceiver imageReceiver = wm3Var.r;
            if (wm3Var.getRootView() != null) {
                float f = imageReceiver.Q0;
                gvb gvbVar = new gvb(wm3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                wm3Var.getRootView().getLocationOnScreen(iArr);
                an.t1(wm3Var, (ViewGroup) wm3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.O0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.P0;
                RectF rectF = gvbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                gvbVar.e = imageReceiver;
                gvbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return gvbVar;
            }
            return null;
        }
        return null;
    }

    public static fvb d(ewb ewbVar) {
        fn8 currentPeerView;
        mm8 mm8Var;
        float x;
        if (ewbVar != null) {
            fvb fvbVar = new fvb(ewbVar, (byte) 1);
            uvb uvbVar = ewbVar.r0;
            if (uvbVar != null && (currentPeerView = uvbVar.getCurrentPeerView()) != null && (mm8Var = currentPeerView.G0) != null) {
                svb svbVar = ewbVar.s;
                float f = 0.0f;
                if (svbVar == null) {
                    x = 0.0f;
                } else {
                    x = svbVar.getX();
                }
                svb svbVar2 = ewbVar.s;
                if (svbVar2 != null) {
                    f = svbVar2.getY();
                }
                fvbVar.c.set(mm8Var.getX() + currentPeerView.getX() + ewbVar.b0 + x + ewbVar.w.getLeft(), mm8Var.getY() + currentPeerView.getY() + ewbVar.a0 + f + ewbVar.w.getTop(), (((x + ewbVar.b0) + ewbVar.w.getRight()) - (ewbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - mm8Var.getRight()), (((f + ewbVar.a0) + ewbVar.w.getBottom()) - (ewbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - mm8Var.getBottom()));
                fvbVar.a = true;
                fvbVar.b = an.M(8.0f);
                fn8 x2 = ewbVar.x();
                if (x2 != null) {
                    fvbVar.f = x2.G0;
                }
                return fvbVar;
            }
            return null;
        }
        return null;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
