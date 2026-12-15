package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class slb {
    public float b;
    public wna d;
    public ImageReceiver e;
    public le8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static qlb b(xna xnaVar) {
        if (xnaVar == null) {
            return null;
        }
        mf0 imageView = xnaVar.getImageView();
        qlb qlbVar = new qlb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = qlbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        qlbVar.d = new wna(imageView.getContext(), null, false, 2131231622, xnaVar.E);
        qlbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return qlbVar;
    }

    public static rlb c(kj3 kj3Var) {
        if (kj3Var != null) {
            ImageReceiver imageReceiver = kj3Var.r;
            if (kj3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                rlb rlbVar = new rlb(kj3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                kj3Var.getRootView().getLocationOnScreen(iArr);
                bm.s1(kj3Var, (ViewGroup) kj3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = rlbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                rlbVar.e = imageReceiver;
                rlbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return rlbVar;
            }
            return null;
        }
        return null;
    }

    public static qlb d(qmb qmbVar) {
        ff8 currentPeerView;
        le8 le8Var;
        float x;
        if (qmbVar != null) {
            qlb qlbVar = new qlb(qmbVar, (byte) 1);
            gmb gmbVar = qmbVar.o0;
            if (gmbVar != null && (currentPeerView = gmbVar.getCurrentPeerView()) != null && (le8Var = currentPeerView.D0) != null) {
                emb embVar = qmbVar.s;
                float f = 0.0f;
                if (embVar == null) {
                    x = 0.0f;
                } else {
                    x = embVar.getX();
                }
                emb embVar2 = qmbVar.s;
                if (embVar2 != null) {
                    f = embVar2.getY();
                }
                qlbVar.c.set(le8Var.getX() + currentPeerView.getX() + qmbVar.Y + x + qmbVar.w.getLeft(), le8Var.getY() + currentPeerView.getY() + qmbVar.X + f + qmbVar.w.getTop(), (((x + qmbVar.Y) + qmbVar.w.getRight()) - (qmbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - le8Var.getRight()), (((f + qmbVar.X) + qmbVar.w.getBottom()) - (qmbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - le8Var.getBottom()));
                qlbVar.a = true;
                qlbVar.b = bm.M(8.0f);
                ff8 w = qmbVar.w();
                if (w != null) {
                    qlbVar.f = w.D0;
                }
                return qlbVar;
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
