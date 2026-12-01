package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class mgb {
    public float b;
    public hja d;
    public ImageReceiver e;
    public z98 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static kgb b(ija ijaVar) {
        if (ijaVar == null) {
            return null;
        }
        ne0 imageView = ijaVar.getImageView();
        kgb kgbVar = new kgb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = kgbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        kgbVar.d = new hja(imageView.getContext(), null, false, 2131231622, ijaVar.E);
        kgbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return kgbVar;
    }

    public static lgb c(th3 th3Var) {
        if (th3Var != null) {
            ImageReceiver imageReceiver = th3Var.r;
            if (th3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                lgb lgbVar = new lgb(th3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                th3Var.getRootView().getLocationOnScreen(iArr);
                gl.q1(th3Var, (ViewGroup) th3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = lgbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                lgbVar.e = imageReceiver;
                lgbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return lgbVar;
            }
            return null;
        }
        return null;
    }

    public static kgb d(khb khbVar) {
        ua8 currentPeerView;
        z98 z98Var;
        float x;
        if (khbVar != null) {
            kgb kgbVar = new kgb(khbVar, (byte) 1);
            ahb ahbVar = khbVar.o0;
            if (ahbVar != null && (currentPeerView = ahbVar.getCurrentPeerView()) != null && (z98Var = currentPeerView.S0) != null) {
                ygb ygbVar = khbVar.s;
                float f = 0.0f;
                if (ygbVar == null) {
                    x = 0.0f;
                } else {
                    x = ygbVar.getX();
                }
                ygb ygbVar2 = khbVar.s;
                if (ygbVar2 != null) {
                    f = ygbVar2.getY();
                }
                kgbVar.c.set(z98Var.getX() + currentPeerView.getX() + khbVar.Y + x + khbVar.w.getLeft(), z98Var.getY() + currentPeerView.getY() + khbVar.X + f + khbVar.w.getTop(), (((x + khbVar.Y) + khbVar.w.getRight()) - (khbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - z98Var.getRight()), (((f + khbVar.X) + khbVar.w.getBottom()) - (khbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - z98Var.getBottom()));
                kgbVar.a = true;
                kgbVar.b = gl.M(8.0f);
                ua8 w = khbVar.w();
                if (w != null) {
                    kgbVar.f = w.S0;
                }
                return kgbVar;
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
