package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class bkb {
    public float b;
    public pma d;
    public ImageReceiver e;
    public od8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static zjb b(qma qmaVar) {
        if (qmaVar == null) {
            return null;
        }
        lf0 imageView = qmaVar.getImageView();
        zjb zjbVar = new zjb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = zjbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        zjbVar.d = new pma(imageView.getContext(), null, false, 2131231622, qmaVar.E);
        zjbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return zjbVar;
    }

    public static akb c(yi3 yi3Var) {
        if (yi3Var != null) {
            ImageReceiver imageReceiver = yi3Var.r;
            if (yi3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                akb akbVar = new akb(yi3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                yi3Var.getRootView().getLocationOnScreen(iArr);
                bm.s1(yi3Var, (ViewGroup) yi3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = akbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                akbVar.e = imageReceiver;
                akbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return akbVar;
            }
            return null;
        }
        return null;
    }

    public static zjb d(zkb zkbVar) {
        ie8 currentPeerView;
        od8 od8Var;
        float x;
        if (zkbVar != null) {
            zjb zjbVar = new zjb(zkbVar, (byte) 1);
            pkb pkbVar = zkbVar.o0;
            if (pkbVar != null && (currentPeerView = pkbVar.getCurrentPeerView()) != null && (od8Var = currentPeerView.C0) != null) {
                nkb nkbVar = zkbVar.s;
                float f = 0.0f;
                if (nkbVar == null) {
                    x = 0.0f;
                } else {
                    x = nkbVar.getX();
                }
                nkb nkbVar2 = zkbVar.s;
                if (nkbVar2 != null) {
                    f = nkbVar2.getY();
                }
                zjbVar.c.set(od8Var.getX() + currentPeerView.getX() + zkbVar.Y + x + zkbVar.w.getLeft(), od8Var.getY() + currentPeerView.getY() + zkbVar.X + f + zkbVar.w.getTop(), (((x + zkbVar.Y) + zkbVar.w.getRight()) - (zkbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - od8Var.getRight()), (((f + zkbVar.X) + zkbVar.w.getBottom()) - (zkbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - od8Var.getBottom()));
                zjbVar.a = true;
                zjbVar.b = bm.M(8.0f);
                ie8 w = zkbVar.w();
                if (w != null) {
                    zjbVar.f = w.C0;
                }
                return zjbVar;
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
