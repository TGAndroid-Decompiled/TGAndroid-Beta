package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class lfb {
    public float b;
    public fia d;
    public ImageReceiver e;
    public z88 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static jfb b(gia giaVar) {
        if (giaVar == null) {
            return null;
        }
        de0 imageView = giaVar.getImageView();
        jfb jfbVar = new jfb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = jfbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        jfbVar.d = new fia(imageView.getContext(), null, false, 2131231622, giaVar.E);
        jfbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return jfbVar;
    }

    public static kfb c(ah3 ah3Var) {
        if (ah3Var != null) {
            ImageReceiver imageReceiver = ah3Var.r;
            if (ah3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                kfb kfbVar = new kfb(ah3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                ah3Var.getRootView().getLocationOnScreen(iArr);
                hl.q1(ah3Var, (ViewGroup) ah3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = kfbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                kfbVar.e = imageReceiver;
                kfbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return kfbVar;
            }
            return null;
        }
        return null;
    }

    public static jfb d(jgb jgbVar) {
        t98 currentPeerView;
        z88 z88Var;
        float x;
        if (jgbVar != null) {
            jfb jfbVar = new jfb(jgbVar, (byte) 1);
            zfb zfbVar = jgbVar.o0;
            if (zfbVar != null && (currentPeerView = zfbVar.getCurrentPeerView()) != null && (z88Var = currentPeerView.S0) != null) {
                xfb xfbVar = jgbVar.s;
                float f = 0.0f;
                if (xfbVar == null) {
                    x = 0.0f;
                } else {
                    x = xfbVar.getX();
                }
                xfb xfbVar2 = jgbVar.s;
                if (xfbVar2 != null) {
                    f = xfbVar2.getY();
                }
                jfbVar.c.set(z88Var.getX() + currentPeerView.getX() + jgbVar.Y + x + jgbVar.w.getLeft(), z88Var.getY() + currentPeerView.getY() + jgbVar.X + f + jgbVar.w.getTop(), (((x + jgbVar.Y) + jgbVar.w.getRight()) - (jgbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - z88Var.getRight()), (((f + jgbVar.X) + jgbVar.w.getBottom()) - (jgbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - z88Var.getBottom()));
                jfbVar.a = true;
                jfbVar.b = hl.M(8.0f);
                t98 w = jgbVar.w();
                if (w != null) {
                    jfbVar.f = w.S0;
                }
                return jfbVar;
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
