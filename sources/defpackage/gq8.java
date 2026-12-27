package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class gq8 extends FrameLayout {
    public vg0 a;
    public FrameLayout b;
    public wk2 c;
    public TextView d;
    public fq8 e;
    public int f;
    public int h;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(ord.Q9, ord.R9, ord.P9);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
    }

    public void setImage(t17 t17Var) {
        fq8 fq8Var = this.e;
        vg0 vg0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232481);
        String str = t17Var.c;
        int i = t17Var.C;
        if (str != null) {
            vg0Var.p(str, null, drawable);
        } else if (t17Var.I != null) {
            vg0Var.s(t17Var.J, t17Var.K, true);
            if (t17Var.d()) {
                fq8Var.setVisibility(4);
                setContentDescription(qo6.M0(2131753915, null));
                StringBuilder l = ayb.l(i, "thumb://", ":");
                l.append(t17Var.I);
                vg0Var.p(l.toString(), null, drawable);
            } else if (t17Var.b) {
                fq8Var.setVisibility(0);
                this.d.setText(an.h0(t17Var.E, false, false));
                setContentDescription(qo6.M0(2131753886, null) + ", " + qo6.z(t17Var.E));
                vg0Var.p("vthumb://" + i + ":" + t17Var.I, null, drawable);
            } else {
                fq8Var.setVisibility(4);
                setContentDescription(qo6.M0(2131753901, null));
                StringBuilder l2 = ayb.l(i, "thumb://", ":");
                l2.append(t17Var.I);
                vg0Var.p(l2.toString(), null, drawable);
            }
        } else {
            vg0Var.setImageDrawable(drawable);
        }
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(x17 x17Var) {
        vg0 vg0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232481);
        TLRPC.PhotoSize photoSize = x17Var.M;
        if (photoSize != null) {
            vg0Var.m(oz5.i(photoSize, x17Var.K), null, drawable, x17Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = x17Var.L;
        if (photoSize2 != null) {
            vg0Var.m(oz5.i(photoSize2, x17Var.K), "80_80", drawable, x17Var);
            return;
        }
        String str = x17Var.c;
        if (str != null) {
            vg0Var.p(str, null, drawable);
            return;
        }
        String str2 = x17Var.D;
        if (str2 != null && str2.length() > 0) {
            vg0Var.p(x17Var.D, null, drawable);
        } else if (vh7.i3(x17Var.J)) {
            vg0Var.m(oz5.c(hk4.y(x17Var.J.thumbs, 320, false, null, false), x17Var.J), null, drawable, x17Var);
        } else {
            vg0Var.setImageDrawable(drawable);
        }
    }
}
