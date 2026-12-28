package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class sjb {
    public float b;
    public tma d;
    public ImageReceiver e;
    public ie8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static qjb b(uma umaVar) {
        if (umaVar == null) {
            return null;
        }
        cg0 imageView = umaVar.getImageView();
        qjb qjbVar = new qjb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = qjbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        qjbVar.d = new tma(imageView.getContext(), null, false, 2131231625, umaVar.H);
        qjbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return qjbVar;
    }

    public static rjb c(yj3 yj3Var) {
        if (yj3Var != null) {
            ImageReceiver imageReceiver = yj3Var.r;
            if (yj3Var.getRootView() != null) {
                float f = imageReceiver.Q0;
                rjb rjbVar = new rjb(yj3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                yj3Var.getRootView().getLocationOnScreen(iArr);
                nm.t1(yj3Var, (ViewGroup) yj3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.O0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.P0;
                RectF rectF = rjbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                rjbVar.e = imageReceiver;
                rjbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return rjbVar;
            }
            return null;
        }
        return null;
    }

    public static qjb d(qkb qkbVar) {
        bf8 currentPeerView;
        ie8 ie8Var;
        float x;
        if (qkbVar != null) {
            qjb qjbVar = new qjb(qkbVar, (byte) 1);
            gkb gkbVar = qkbVar.r0;
            if (gkbVar != null && (currentPeerView = gkbVar.getCurrentPeerView()) != null && (ie8Var = currentPeerView.G0) != null) {
                ekb ekbVar = qkbVar.s;
                float f = 0.0f;
                if (ekbVar == null) {
                    x = 0.0f;
                } else {
                    x = ekbVar.getX();
                }
                ekb ekbVar2 = qkbVar.s;
                if (ekbVar2 != null) {
                    f = ekbVar2.getY();
                }
                qjbVar.c.set(ie8Var.getX() + currentPeerView.getX() + qkbVar.b0 + x + qkbVar.w.getLeft(), ie8Var.getY() + currentPeerView.getY() + qkbVar.a0 + f + qkbVar.w.getTop(), (((x + qkbVar.b0) + qkbVar.w.getRight()) - (qkbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ie8Var.getRight()), (((f + qkbVar.a0) + qkbVar.w.getBottom()) - (qkbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ie8Var.getBottom()));
                qjbVar.a = true;
                qjbVar.b = nm.M(8.0f);
                bf8 x2 = qkbVar.x();
                if (x2 != null) {
                    qjbVar.f = x2.G0;
                }
                return qjbVar;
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
