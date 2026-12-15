package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class plb {
    public float b;
    public vna d;
    public ImageReceiver e;
    public ke8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static nlb b(wna wnaVar) {
        if (wnaVar == null) {
            return null;
        }
        mf0 imageView = wnaVar.getImageView();
        nlb nlbVar = new nlb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = nlbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        nlbVar.d = new vna(imageView.getContext(), null, false, 2131231622, wnaVar.E);
        nlbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return nlbVar;
    }

    public static olb c(kj3 kj3Var) {
        if (kj3Var != null) {
            ImageReceiver imageReceiver = kj3Var.r;
            if (kj3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                olb olbVar = new olb(kj3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                kj3Var.getRootView().getLocationOnScreen(iArr);
                bm.s1(kj3Var, (ViewGroup) kj3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = olbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                olbVar.e = imageReceiver;
                olbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return olbVar;
            }
            return null;
        }
        return null;
    }

    public static nlb d(nmb nmbVar) {
        ef8 currentPeerView;
        ke8 ke8Var;
        float x;
        if (nmbVar != null) {
            nlb nlbVar = new nlb(nmbVar, (byte) 1);
            dmb dmbVar = nmbVar.o0;
            if (dmbVar != null && (currentPeerView = dmbVar.getCurrentPeerView()) != null && (ke8Var = currentPeerView.D0) != null) {
                bmb bmbVar = nmbVar.s;
                float f = 0.0f;
                if (bmbVar == null) {
                    x = 0.0f;
                } else {
                    x = bmbVar.getX();
                }
                bmb bmbVar2 = nmbVar.s;
                if (bmbVar2 != null) {
                    f = bmbVar2.getY();
                }
                nlbVar.c.set(ke8Var.getX() + currentPeerView.getX() + nmbVar.Y + x + nmbVar.w.getLeft(), ke8Var.getY() + currentPeerView.getY() + nmbVar.X + f + nmbVar.w.getTop(), (((x + nmbVar.Y) + nmbVar.w.getRight()) - (nmbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ke8Var.getRight()), (((f + nmbVar.X) + nmbVar.w.getBottom()) - (nmbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ke8Var.getBottom()));
                nlbVar.a = true;
                nlbVar.b = bm.M(8.0f);
                ef8 w = nmbVar.w();
                if (w != null) {
                    nlbVar.f = w.D0;
                }
                return nlbVar;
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
