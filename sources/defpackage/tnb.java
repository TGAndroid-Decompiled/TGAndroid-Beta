package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class tnb {
    public float b;
    public vpa d;
    public ImageReceiver e;
    public cg8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static rnb b(wpa wpaVar) {
        if (wpaVar == null) {
            return null;
        }
        mf0 imageView = wpaVar.getImageView();
        rnb rnbVar = new rnb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = rnbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        rnbVar.d = new vpa(imageView.getContext(), null, false, 2131231624, wpaVar.E);
        rnbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return rnbVar;
    }

    public static snb c(jj3 jj3Var) {
        if (jj3Var != null) {
            ImageReceiver imageReceiver = jj3Var.r;
            if (jj3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                snb snbVar = new snb(jj3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                jj3Var.getRootView().getLocationOnScreen(iArr);
                bm.t1(jj3Var, (ViewGroup) jj3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = snbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                snbVar.e = imageReceiver;
                snbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return snbVar;
            }
            return null;
        }
        return null;
    }

    public static rnb d(qob qobVar) {
        vg8 currentPeerView;
        cg8 cg8Var;
        float x;
        if (qobVar != null) {
            rnb rnbVar = new rnb(qobVar, (byte) 1);
            gob gobVar = qobVar.o0;
            if (gobVar != null && (currentPeerView = gobVar.getCurrentPeerView()) != null && (cg8Var = currentPeerView.D0) != null) {
                eob eobVar = qobVar.s;
                float f = 0.0f;
                if (eobVar == null) {
                    x = 0.0f;
                } else {
                    x = eobVar.getX();
                }
                eob eobVar2 = qobVar.s;
                if (eobVar2 != null) {
                    f = eobVar2.getY();
                }
                rnbVar.c.set(cg8Var.getX() + currentPeerView.getX() + qobVar.Y + x + qobVar.w.getLeft(), cg8Var.getY() + currentPeerView.getY() + qobVar.X + f + qobVar.w.getTop(), (((x + qobVar.Y) + qobVar.w.getRight()) - (qobVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - cg8Var.getRight()), (((f + qobVar.X) + qobVar.w.getBottom()) - (qobVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - cg8Var.getBottom()));
                rnbVar.a = true;
                rnbVar.b = bm.M(8.0f);
                vg8 x2 = qobVar.x();
                if (x2 != null) {
                    rnbVar.f = x2.D0;
                }
                return rnbVar;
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
