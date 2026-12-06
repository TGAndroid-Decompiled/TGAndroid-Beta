package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class fjb {
    public float b;
    public sla d;
    public ImageReceiver e;
    public kc8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static djb b(tla tlaVar) {
        if (tlaVar == null) {
            return null;
        }
        gf0 imageView = tlaVar.getImageView();
        djb djbVar = new djb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = djbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        djbVar.d = new sla(imageView.getContext(), null, false, 2131231622, tlaVar.E);
        djbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return djbVar;
    }

    public static ejb c(si3 si3Var) {
        if (si3Var != null) {
            ImageReceiver imageReceiver = si3Var.r;
            if (si3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                ejb ejbVar = new ejb(si3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                si3Var.getRootView().getLocationOnScreen(iArr);
                ul.r1(si3Var, (ViewGroup) si3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = ejbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                ejbVar.e = imageReceiver;
                ejbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return ejbVar;
            }
            return null;
        }
        return null;
    }

    public static djb d(dkb dkbVar) {
        dd8 currentPeerView;
        kc8 kc8Var;
        float x;
        if (dkbVar != null) {
            djb djbVar = new djb(dkbVar, (byte) 1);
            tjb tjbVar = dkbVar.o0;
            if (tjbVar != null && (currentPeerView = tjbVar.getCurrentPeerView()) != null && (kc8Var = currentPeerView.C0) != null) {
                rjb rjbVar = dkbVar.s;
                float f = 0.0f;
                if (rjbVar == null) {
                    x = 0.0f;
                } else {
                    x = rjbVar.getX();
                }
                rjb rjbVar2 = dkbVar.s;
                if (rjbVar2 != null) {
                    f = rjbVar2.getY();
                }
                djbVar.c.set(kc8Var.getX() + currentPeerView.getX() + dkbVar.Y + x + dkbVar.w.getLeft(), kc8Var.getY() + currentPeerView.getY() + dkbVar.X + f + dkbVar.w.getTop(), (((x + dkbVar.Y) + dkbVar.w.getRight()) - (dkbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - kc8Var.getRight()), (((f + dkbVar.X) + dkbVar.w.getBottom()) - (dkbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - kc8Var.getBottom()));
                djbVar.a = true;
                djbVar.b = ul.M(8.0f);
                dd8 w = dkbVar.w();
                if (w != null) {
                    djbVar.f = w.C0;
                }
                return djbVar;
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
