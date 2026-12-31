package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.w;
public final class lf8 implements qk, te, s38, xq5, lx7 {
    public final PhotoViewer a;

    public lf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        Drawable[] drawableArr = PhotoViewer.m9;
        this.a.G1(z, i, i2, false, false, false);
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ki8 ki8Var;
        int i;
        Bitmap m;
        boolean z4;
        int i2;
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        if (imageReceiver == photoViewer.E4 && z && !z2) {
            if (!photoViewer.v1 && ((photoViewer.w4 == 1 || (i2 = photoViewer.g2) == 1 || i2 == 11) && photoViewer.G1 != null && (m = imageReceiver.m()) != null)) {
                pd8 pd8Var = photoViewer.G1;
                int i3 = imageReceiver.Y;
                int i4 = photoViewer.g2;
                if (i4 != 1 && i4 != 11) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                pd8Var.b(m, i3, z4, true, photoViewer.H1, null, null);
            }
            if (photoViewer.A4.getVisibility() == 0) {
                photoViewer.i0.requestLayout();
            }
            photoViewer.L();
        }
        if (imageReceiver == photoViewer.E4 && z && (ki8Var = photoViewer.d) != null && ki8Var.J() && !photoViewer.m5 && (i = photoViewer.g2) != 1 && i != 11) {
            if (!photoViewer.V5) {
                photoViewer.W5 = true;
            } else {
                photoViewer.X1();
            }
        }
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        ef8 ef8Var = photoViewer.x4;
        Rect rect = photoViewer.w2;
        Rect rect2 = new Rect(rect);
        ut5 J0 = pm.J0(qbgVar, false);
        int i = qbgVar.a.f(647).d;
        int i2 = J0.a;
        int i3 = J0.b;
        int i4 = J0.c;
        rect.set(i2, i3, i4, i);
        if (!rect2.equals(rect)) {
            byte b = photoViewer.p4;
            if (b == 1 || b == 3) {
                ClippingImageView clippingImageView = photoViewer.l0;
                clippingImageView.setTranslationX(clippingImageView.getTranslationX() - rect.left);
                photoViewer.m4[0][2] = photoViewer.l0.getTranslationX();
            }
            w wVar = photoViewer.k0;
            if (wVar != null) {
                wVar.requestLayout();
            }
        }
        View view2 = photoViewer.n0;
        if (view2 != null) {
            photoViewer.o0 = rect.bottom;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            int i5 = photoViewer.o0;
            marginLayoutParams.height = i5;
            marginLayoutParams.bottomMargin = (-i5) / 2;
            photoViewer.n0.setLayoutParams(marginLayoutParams);
        }
        photoViewer.i0.setPadding(i2, 0, i4, 0);
        if (photoViewer.J != null) {
            pm.r(ef8Var);
            if (photoViewer.e && photoViewer.p4 == 0) {
                pm.i3(ef8Var, 200L);
            }
        }
        return qbg.b;
    }

    @Override
    public final void q(bf bfVar, int i) {
        Drawable[] drawableArr = PhotoViewer.m9;
        this.a.p2(0);
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }
}
