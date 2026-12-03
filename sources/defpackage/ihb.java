package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class ihb {
    public float b;
    public aka d;
    public ImageReceiver e;
    public sa8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static ghb b(bka bkaVar) {
        if (bkaVar == null) {
            return null;
        }
        af0 imageView = bkaVar.getImageView();
        ghb ghbVar = new ghb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = ghbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        ghbVar.d = new aka(imageView.getContext(), null, false, 2131231622, bkaVar.E);
        ghbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return ghbVar;
    }

    public static hhb c(mi3 mi3Var) {
        if (mi3Var != null) {
            ImageReceiver imageReceiver = mi3Var.r;
            if (mi3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                hhb hhbVar = new hhb(mi3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                mi3Var.getRootView().getLocationOnScreen(iArr);
                ol.q1(mi3Var, (ViewGroup) mi3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = hhbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                hhbVar.e = imageReceiver;
                hhbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return hhbVar;
            }
            return null;
        }
        return null;
    }

    public static ghb d(gib gibVar) {
        nb8 currentPeerView;
        sa8 sa8Var;
        float x;
        if (gibVar != null) {
            ghb ghbVar = new ghb(gibVar, (byte) 1);
            whb whbVar = gibVar.o0;
            if (whbVar != null && (currentPeerView = whbVar.getCurrentPeerView()) != null && (sa8Var = currentPeerView.W0) != null) {
                uhb uhbVar = gibVar.s;
                float f = 0.0f;
                if (uhbVar == null) {
                    x = 0.0f;
                } else {
                    x = uhbVar.getX();
                }
                uhb uhbVar2 = gibVar.s;
                if (uhbVar2 != null) {
                    f = uhbVar2.getY();
                }
                ghbVar.c.set(sa8Var.getX() + currentPeerView.getX() + gibVar.Y + x + gibVar.w.getLeft(), sa8Var.getY() + currentPeerView.getY() + gibVar.X + f + gibVar.w.getTop(), (((x + gibVar.Y) + gibVar.w.getRight()) - (gibVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - sa8Var.getRight()), (((f + gibVar.X) + gibVar.w.getBottom()) - (gibVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - sa8Var.getBottom()));
                ghbVar.a = true;
                ghbVar.b = ol.M(8.0f);
                nb8 x2 = gibVar.x();
                if (x2 != null) {
                    ghbVar.f = x2.W0;
                }
                return ghbVar;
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
