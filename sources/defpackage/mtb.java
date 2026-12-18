package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class mtb {
    public float b;
    public wva d;
    public ImageReceiver e;
    public el8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static ktb b(xva xvaVar) {
        if (xvaVar == null) {
            return null;
        }
        xf0 imageView = xvaVar.getImageView();
        ktb ktbVar = new ktb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = ktbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        ktbVar.d = new wva(imageView.getContext(), null, false, 2131231624, xvaVar.H);
        ktbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return ktbVar;
    }

    public static ltb c(yl3 yl3Var) {
        if (yl3Var != null) {
            ImageReceiver imageReceiver = yl3Var.r;
            if (yl3Var.getRootView() != null) {
                float f = imageReceiver.Q0;
                ltb ltbVar = new ltb(yl3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                yl3Var.getRootView().getLocationOnScreen(iArr);
                cm.s1(yl3Var, (ViewGroup) yl3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.O0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.P0;
                RectF rectF = ltbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                ltbVar.e = imageReceiver;
                ltbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return ltbVar;
            }
            return null;
        }
        return null;
    }

    public static ktb d(kub kubVar) {
        xl8 currentPeerView;
        el8 el8Var;
        float x;
        if (kubVar != null) {
            ktb ktbVar = new ktb(kubVar, (byte) 1);
            aub aubVar = kubVar.r0;
            if (aubVar != null && (currentPeerView = aubVar.getCurrentPeerView()) != null && (el8Var = currentPeerView.G0) != null) {
                ytb ytbVar = kubVar.s;
                float f = 0.0f;
                if (ytbVar == null) {
                    x = 0.0f;
                } else {
                    x = ytbVar.getX();
                }
                ytb ytbVar2 = kubVar.s;
                if (ytbVar2 != null) {
                    f = ytbVar2.getY();
                }
                ktbVar.c.set(el8Var.getX() + currentPeerView.getX() + kubVar.b0 + x + kubVar.w.getLeft(), el8Var.getY() + currentPeerView.getY() + kubVar.a0 + f + kubVar.w.getTop(), (((x + kubVar.b0) + kubVar.w.getRight()) - (kubVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - el8Var.getRight()), (((f + kubVar.a0) + kubVar.w.getBottom()) - (kubVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - el8Var.getBottom()));
                ktbVar.a = true;
                ktbVar.b = cm.M(8.0f);
                xl8 x2 = kubVar.x();
                if (x2 != null) {
                    ktbVar.f = x2.G0;
                }
                return ktbVar;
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
