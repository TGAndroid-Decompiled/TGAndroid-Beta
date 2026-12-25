package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class pub {
    public float b;
    public lwa d;
    public ImageReceiver e;
    public ql8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static nub b(mwa mwaVar) {
        if (mwaVar == null) {
            return null;
        }
        yg0 imageView = mwaVar.getImageView();
        nub nubVar = new nub(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = nubVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        nubVar.d = new lwa(imageView.getContext(), null, false, 2131231625, mwaVar.H);
        nubVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return nubVar;
    }

    public static oub c(bn3 bn3Var) {
        if (bn3Var != null) {
            ImageReceiver imageReceiver = bn3Var.r;
            if (bn3Var.getRootView() != null) {
                float f = imageReceiver.Q0;
                oub oubVar = new oub(bn3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                bn3Var.getRootView().getLocationOnScreen(iArr);
                cn.t1(bn3Var, (ViewGroup) bn3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.O0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.P0;
                RectF rectF = oubVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                oubVar.e = imageReceiver;
                oubVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return oubVar;
            }
            return null;
        }
        return null;
    }

    public static nub d(nvb nvbVar) {
        jm8 currentPeerView;
        ql8 ql8Var;
        float x;
        if (nvbVar != null) {
            nub nubVar = new nub(nvbVar, (byte) 1);
            dvb dvbVar = nvbVar.r0;
            if (dvbVar != null && (currentPeerView = dvbVar.getCurrentPeerView()) != null && (ql8Var = currentPeerView.G0) != null) {
                bvb bvbVar = nvbVar.s;
                float f = 0.0f;
                if (bvbVar == null) {
                    x = 0.0f;
                } else {
                    x = bvbVar.getX();
                }
                bvb bvbVar2 = nvbVar.s;
                if (bvbVar2 != null) {
                    f = bvbVar2.getY();
                }
                nubVar.c.set(ql8Var.getX() + currentPeerView.getX() + nvbVar.b0 + x + nvbVar.w.getLeft(), ql8Var.getY() + currentPeerView.getY() + nvbVar.a0 + f + nvbVar.w.getTop(), (((x + nvbVar.b0) + nvbVar.w.getRight()) - (nvbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ql8Var.getRight()), (((f + nvbVar.a0) + nvbVar.w.getBottom()) - (nvbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ql8Var.getBottom()));
                nubVar.a = true;
                nubVar.b = cn.M(8.0f);
                jm8 w = nvbVar.w();
                if (w != null) {
                    nubVar.f = w.G0;
                }
                return nubVar;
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
