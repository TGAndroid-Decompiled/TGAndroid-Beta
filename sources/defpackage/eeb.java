package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class eeb {
    public float b;
    public zga d;
    public ImageReceiver e;
    public s78 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static ceb b(aha ahaVar) {
        if (ahaVar == null) {
            return null;
        }
        de0 imageView = ahaVar.getImageView();
        ceb cebVar = new ceb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = cebVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        cebVar.d = new zga(imageView.getContext(), null, false, 2131231622, ahaVar.E);
        cebVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return cebVar;
    }

    public static deb c(xg3 xg3Var) {
        if (xg3Var != null) {
            ImageReceiver imageReceiver = xg3Var.r;
            if (xg3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                deb debVar = new deb(xg3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                xg3Var.getRootView().getLocationOnScreen(iArr);
                gl.q1(xg3Var, (ViewGroup) xg3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = debVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                debVar.e = imageReceiver;
                debVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return debVar;
            }
            return null;
        }
        return null;
    }

    public static ceb d(cfb cfbVar) {
        m88 currentPeerView;
        s78 s78Var;
        float x;
        if (cfbVar != null) {
            ceb cebVar = new ceb(cfbVar, (byte) 1);
            seb sebVar = cfbVar.o0;
            if (sebVar != null && (currentPeerView = sebVar.getCurrentPeerView()) != null && (s78Var = currentPeerView.M0) != null) {
                qeb qebVar = cfbVar.s;
                float f = 0.0f;
                if (qebVar == null) {
                    x = 0.0f;
                } else {
                    x = qebVar.getX();
                }
                qeb qebVar2 = cfbVar.s;
                if (qebVar2 != null) {
                    f = qebVar2.getY();
                }
                cebVar.c.set(s78Var.getX() + currentPeerView.getX() + cfbVar.Y + x + cfbVar.w.getLeft(), s78Var.getY() + currentPeerView.getY() + cfbVar.X + f + cfbVar.w.getTop(), (((x + cfbVar.Y) + cfbVar.w.getRight()) - (cfbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - s78Var.getRight()), (((f + cfbVar.X) + cfbVar.w.getBottom()) - (cfbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - s78Var.getBottom()));
                cebVar.a = true;
                cebVar.b = gl.M(8.0f);
                m88 w = cfbVar.w();
                if (w != null) {
                    cebVar.f = w.M0;
                }
                return cebVar;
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
