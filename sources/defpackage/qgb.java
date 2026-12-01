package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class qgb {
    public float b;
    public lja d;
    public ImageReceiver e;
    public da8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static ogb b(mja mjaVar) {
        if (mjaVar == null) {
            return null;
        }
        ne0 imageView = mjaVar.getImageView();
        ogb ogbVar = new ogb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = ogbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        ogbVar.d = new lja(imageView.getContext(), null, false, 2131231622, mjaVar.E);
        ogbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return ogbVar;
    }

    public static pgb c(th3 th3Var) {
        if (th3Var != null) {
            ImageReceiver imageReceiver = th3Var.r;
            if (th3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                pgb pgbVar = new pgb(th3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                th3Var.getRootView().getLocationOnScreen(iArr);
                gl.q1(th3Var, (ViewGroup) th3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = pgbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                pgbVar.e = imageReceiver;
                pgbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return pgbVar;
            }
            return null;
        }
        return null;
    }

    public static ogb d(ohb ohbVar) {
        ya8 currentPeerView;
        da8 da8Var;
        float x;
        if (ohbVar != null) {
            ogb ogbVar = new ogb(ohbVar, (byte) 1);
            ehb ehbVar = ohbVar.o0;
            if (ehbVar != null && (currentPeerView = ehbVar.getCurrentPeerView()) != null && (da8Var = currentPeerView.S0) != null) {
                chb chbVar = ohbVar.s;
                float f = 0.0f;
                if (chbVar == null) {
                    x = 0.0f;
                } else {
                    x = chbVar.getX();
                }
                chb chbVar2 = ohbVar.s;
                if (chbVar2 != null) {
                    f = chbVar2.getY();
                }
                ogbVar.c.set(da8Var.getX() + currentPeerView.getX() + ohbVar.Y + x + ohbVar.w.getLeft(), da8Var.getY() + currentPeerView.getY() + ohbVar.X + f + ohbVar.w.getTop(), (((x + ohbVar.Y) + ohbVar.w.getRight()) - (ohbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - da8Var.getRight()), (((f + ohbVar.X) + ohbVar.w.getBottom()) - (ohbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - da8Var.getBottom()));
                ogbVar.a = true;
                ogbVar.b = gl.M(8.0f);
                ya8 w = ohbVar.w();
                if (w != null) {
                    ogbVar.f = w.S0;
                }
                return ogbVar;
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
