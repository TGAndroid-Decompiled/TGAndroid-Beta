package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class ovb {
    public float b;
    public lxa d;
    public ImageReceiver e;
    public qm8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static mvb b(mxa mxaVar) {
        if (mxaVar == null) {
            return null;
        }
        yg0 imageView = mxaVar.getImageView();
        mvb mvbVar = new mvb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = mvbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        mvbVar.d = new lxa(imageView.getContext(), null, false, 2131231625, mxaVar.H);
        mvbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return mvbVar;
    }

    public static nvb c(dn3 dn3Var) {
        if (dn3Var != null) {
            ImageReceiver imageReceiver = dn3Var.r;
            if (dn3Var.getRootView() != null) {
                float f = imageReceiver.Q0;
                nvb nvbVar = new nvb(dn3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                dn3Var.getRootView().getLocationOnScreen(iArr);
                cn.t1(dn3Var, (ViewGroup) dn3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.O0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.P0;
                RectF rectF = nvbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                nvbVar.e = imageReceiver;
                nvbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return nvbVar;
            }
            return null;
        }
        return null;
    }

    public static mvb d(lwb lwbVar) {
        jn8 currentPeerView;
        qm8 qm8Var;
        float x;
        if (lwbVar != null) {
            mvb mvbVar = new mvb(lwbVar, (byte) 1);
            bwb bwbVar = lwbVar.r0;
            if (bwbVar != null && (currentPeerView = bwbVar.getCurrentPeerView()) != null && (qm8Var = currentPeerView.G0) != null) {
                zvb zvbVar = lwbVar.s;
                float f = 0.0f;
                if (zvbVar == null) {
                    x = 0.0f;
                } else {
                    x = zvbVar.getX();
                }
                zvb zvbVar2 = lwbVar.s;
                if (zvbVar2 != null) {
                    f = zvbVar2.getY();
                }
                mvbVar.c.set(qm8Var.getX() + currentPeerView.getX() + lwbVar.b0 + x + lwbVar.w.getLeft(), qm8Var.getY() + currentPeerView.getY() + lwbVar.a0 + f + lwbVar.w.getTop(), (((x + lwbVar.b0) + lwbVar.w.getRight()) - (lwbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - qm8Var.getRight()), (((f + lwbVar.a0) + lwbVar.w.getBottom()) - (lwbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - qm8Var.getBottom()));
                mvbVar.a = true;
                mvbVar.b = cn.M(8.0f);
                jn8 w = lwbVar.w();
                if (w != null) {
                    mvbVar.f = w.G0;
                }
                return mvbVar;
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
