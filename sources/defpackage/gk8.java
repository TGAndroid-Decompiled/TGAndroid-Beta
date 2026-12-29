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
public final class gk8 implements ok, re, c88, fu5, t18 {
    public final PhotoViewer a;

    public gk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        fn8 fn8Var;
        int i;
        Bitmap m;
        boolean z4;
        int i2;
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        if (imageReceiver == photoViewer.E4 && z && !z2) {
            if (!photoViewer.v1 && ((photoViewer.w4 == 1 || (i2 = photoViewer.g2) == 1 || i2 == 11) && photoViewer.G1 != null && (m = imageReceiver.m()) != null)) {
                li8 li8Var = photoViewer.G1;
                int i3 = imageReceiver.Y;
                int i4 = photoViewer.g2;
                if (i4 != 1 && i4 != 11) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                li8Var.b(m, i3, z4, true, photoViewer.H1, null, null);
            }
            if (photoViewer.A4.getVisibility() == 0) {
                photoViewer.i0.requestLayout();
            }
            photoViewer.M();
        }
        if (imageReceiver == photoViewer.E4 && z && (fn8Var = photoViewer.d) != null && fn8Var.J() && !photoViewer.m5 && (i = photoViewer.g2) != 1 && i != 11) {
            if (!photoViewer.V5) {
                photoViewer.W5 = true;
            } else {
                photoViewer.X1();
            }
        }
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        Drawable[] drawableArr = PhotoViewer.m9;
        this.a.G1(z, i, i2, false, false, false);
    }

    @Override
    public final void u(ze zeVar, int i) {
        Drawable[] drawableArr = PhotoViewer.m9;
        this.a.p2(0);
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        zj8 zj8Var = photoViewer.x4;
        Rect rect = photoViewer.w2;
        Rect rect2 = new Rect(rect);
        ex5 J0 = nm.J0(b4gVar, false);
        int i = b4gVar.a.f(647).d;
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
            nm.r(zj8Var);
            if (photoViewer.e && photoViewer.p4 == 0) {
                nm.i3(zj8Var, 200L);
            }
        }
        return b4g.b;
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
