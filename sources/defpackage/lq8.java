package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class lq8 extends FrameLayout {
    public yg0 a;
    public FrameLayout b;
    public fl2 c;
    public TextView d;
    public kq8 e;
    public int f;
    public int h;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(l8c.Q9, l8c.R9, l8c.P9);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
    }

    public void setImage(a27 a27Var) {
        kq8 kq8Var = this.e;
        yg0 yg0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232481);
        String str = a27Var.c;
        int i = a27Var.C;
        if (str != null) {
            yg0Var.p(str, null, drawable);
        } else if (a27Var.I != null) {
            yg0Var.s(a27Var.J, a27Var.K, true);
            if (a27Var.d()) {
                kq8Var.setVisibility(4);
                setContentDescription(xo6.M0(2131753915, null));
                StringBuilder k = xyb.k(i, "thumb://", ":");
                k.append(a27Var.I);
                yg0Var.p(k.toString(), null, drawable);
            } else if (a27Var.b) {
                kq8Var.setVisibility(0);
                this.d.setText(cn.h0(a27Var.E, false, false));
                setContentDescription(xo6.M0(2131753886, null) + ", " + xo6.z(a27Var.E));
                yg0Var.p("vthumb://" + i + ":" + a27Var.I, null, drawable);
            } else {
                kq8Var.setVisibility(4);
                setContentDescription(xo6.M0(2131753901, null));
                StringBuilder k2 = xyb.k(i, "thumb://", ":");
                k2.append(a27Var.I);
                yg0Var.p(k2.toString(), null, drawable);
            }
        } else {
            yg0Var.setImageDrawable(drawable);
        }
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(e27 e27Var) {
        yg0 yg0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232481);
        TLRPC.PhotoSize photoSize = e27Var.M;
        if (photoSize != null) {
            yg0Var.m(xz5.i(photoSize, e27Var.K), null, drawable, e27Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = e27Var.L;
        if (photoSize2 != null) {
            yg0Var.m(xz5.i(photoSize2, e27Var.K), "80_80", drawable, e27Var);
            return;
        }
        String str = e27Var.c;
        if (str != null) {
            yg0Var.p(str, null, drawable);
            return;
        }
        String str2 = e27Var.D;
        if (str2 != null && str2.length() > 0) {
            yg0Var.p(e27Var.D, null, drawable);
        } else if (fi7.i3(e27Var.J)) {
            yg0Var.m(xz5.c(ok4.y(e27Var.J.thumbs, 320, false, null, false), e27Var.J), null, drawable, e27Var);
        } else {
            yg0Var.setImageDrawable(drawable);
        }
    }
}
