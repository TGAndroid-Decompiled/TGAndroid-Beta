package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class jhb {
    public float b;
    public bka d;
    public ImageReceiver e;
    public ta8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static hhb b(cka ckaVar) {
        if (ckaVar == null) {
            return null;
        }
        bf0 imageView = ckaVar.getImageView();
        hhb hhbVar = new hhb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = hhbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        hhbVar.d = new bka(imageView.getContext(), null, false, 2131231622, ckaVar.E);
        hhbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return hhbVar;
    }

    public static ihb c(ni3 ni3Var) {
        if (ni3Var != null) {
            ImageReceiver imageReceiver = ni3Var.r;
            if (ni3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                ihb ihbVar = new ihb(ni3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                ni3Var.getRootView().getLocationOnScreen(iArr);
                pl.r1(ni3Var, (ViewGroup) ni3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = ihbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                ihbVar.e = imageReceiver;
                ihbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return ihbVar;
            }
            return null;
        }
        return null;
    }

    public static hhb d(hib hibVar) {
        ob8 currentPeerView;
        ta8 ta8Var;
        float x;
        if (hibVar != null) {
            hhb hhbVar = new hhb(hibVar, (byte) 1);
            xhb xhbVar = hibVar.o0;
            if (xhbVar != null && (currentPeerView = xhbVar.getCurrentPeerView()) != null && (ta8Var = currentPeerView.W0) != null) {
                vhb vhbVar = hibVar.s;
                float f = 0.0f;
                if (vhbVar == null) {
                    x = 0.0f;
                } else {
                    x = vhbVar.getX();
                }
                vhb vhbVar2 = hibVar.s;
                if (vhbVar2 != null) {
                    f = vhbVar2.getY();
                }
                hhbVar.c.set(ta8Var.getX() + currentPeerView.getX() + hibVar.Y + x + hibVar.w.getLeft(), ta8Var.getY() + currentPeerView.getY() + hibVar.X + f + hibVar.w.getTop(), (((x + hibVar.Y) + hibVar.w.getRight()) - (hibVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ta8Var.getRight()), (((f + hibVar.X) + hibVar.w.getBottom()) - (hibVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ta8Var.getBottom()));
                hhbVar.a = true;
                hhbVar.b = pl.M(8.0f);
                ob8 x2 = hibVar.x();
                if (x2 != null) {
                    hhbVar.f = x2.W0;
                }
                return hhbVar;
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
