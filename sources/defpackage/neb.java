package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class neb {
    public float b;
    public gha d;
    public ImageReceiver e;
    public c88 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static leb b(hha hhaVar) {
        if (hhaVar == null) {
            return null;
        }
        df0 imageView = hhaVar.getImageView();
        leb lebVar = new leb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = lebVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        lebVar.d = new gha(imageView.getContext(), null, false, 2131231620, hhaVar.E);
        lebVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return lebVar;
    }

    public static meb c(xh3 xh3Var) {
        if (xh3Var != null) {
            ImageReceiver imageReceiver = xh3Var.r;
            if (xh3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                meb mebVar = new meb(xh3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                xh3Var.getRootView().getLocationOnScreen(iArr);
                hm.p1(xh3Var, (ViewGroup) xh3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = mebVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                mebVar.e = imageReceiver;
                mebVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return mebVar;
            }
            return null;
        }
        return null;
    }

    public static leb d(lfb lfbVar) {
        x88 currentPeerView;
        c88 c88Var;
        float x;
        if (lfbVar != null) {
            leb lebVar = new leb(lfbVar, (byte) 1);
            bfb bfbVar = lfbVar.o0;
            if (bfbVar != null && (currentPeerView = bfbVar.getCurrentPeerView()) != null && (c88Var = currentPeerView.S0) != null) {
                zeb zebVar = lfbVar.s;
                float f = 0.0f;
                if (zebVar == null) {
                    x = 0.0f;
                } else {
                    x = zebVar.getX();
                }
                zeb zebVar2 = lfbVar.s;
                if (zebVar2 != null) {
                    f = zebVar2.getY();
                }
                lebVar.c.set(c88Var.getX() + currentPeerView.getX() + lfbVar.Y + x + lfbVar.w.getLeft(), c88Var.getY() + currentPeerView.getY() + lfbVar.X + f + lfbVar.w.getTop(), (((x + lfbVar.Y) + lfbVar.w.getRight()) - (lfbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - c88Var.getRight()), (((f + lfbVar.X) + lfbVar.w.getBottom()) - (lfbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - c88Var.getBottom()));
                lebVar.a = true;
                lebVar.b = hm.L(8.0f);
                x88 w = lfbVar.w();
                if (w != null) {
                    lebVar.f = w.S0;
                }
                return lebVar;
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
