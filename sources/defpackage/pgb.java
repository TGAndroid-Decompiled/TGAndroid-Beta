package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class pgb {
    public float b;
    public kja d;
    public ImageReceiver e;
    public ca8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static ngb b(lja ljaVar) {
        if (ljaVar == null) {
            return null;
        }
        ne0 imageView = ljaVar.getImageView();
        ngb ngbVar = new ngb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = ngbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        ngbVar.d = new kja(imageView.getContext(), null, false, 2131231622, ljaVar.E);
        ngbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return ngbVar;
    }

    public static ogb c(th3 th3Var) {
        if (th3Var != null) {
            ImageReceiver imageReceiver = th3Var.r;
            if (th3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                ogb ogbVar = new ogb(th3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                th3Var.getRootView().getLocationOnScreen(iArr);
                gl.q1(th3Var, (ViewGroup) th3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = ogbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                ogbVar.e = imageReceiver;
                ogbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return ogbVar;
            }
            return null;
        }
        return null;
    }

    public static ngb d(nhb nhbVar) {
        xa8 currentPeerView;
        ca8 ca8Var;
        float x;
        if (nhbVar != null) {
            ngb ngbVar = new ngb(nhbVar, (byte) 1);
            dhb dhbVar = nhbVar.o0;
            if (dhbVar != null && (currentPeerView = dhbVar.getCurrentPeerView()) != null && (ca8Var = currentPeerView.S0) != null) {
                bhb bhbVar = nhbVar.s;
                float f = 0.0f;
                if (bhbVar == null) {
                    x = 0.0f;
                } else {
                    x = bhbVar.getX();
                }
                bhb bhbVar2 = nhbVar.s;
                if (bhbVar2 != null) {
                    f = bhbVar2.getY();
                }
                ngbVar.c.set(ca8Var.getX() + currentPeerView.getX() + nhbVar.Y + x + nhbVar.w.getLeft(), ca8Var.getY() + currentPeerView.getY() + nhbVar.X + f + nhbVar.w.getTop(), (((x + nhbVar.Y) + nhbVar.w.getRight()) - (nhbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ca8Var.getRight()), (((f + nhbVar.X) + nhbVar.w.getBottom()) - (nhbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ca8Var.getBottom()));
                ngbVar.a = true;
                ngbVar.b = gl.M(8.0f);
                xa8 w = nhbVar.w();
                if (w != null) {
                    ngbVar.f = w.S0;
                }
                return ngbVar;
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
