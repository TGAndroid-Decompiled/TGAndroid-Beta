package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class lp8 extends FrameLayout {
    public yg0 a;
    public FrameLayout b;
    public dl2 c;
    public TextView d;
    public kp8 e;
    public int f;
    public int h;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(d7c.Q9, d7c.R9, d7c.P9);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
    }

    public void setImage(l17 l17Var) {
        kp8 kp8Var = this.e;
        yg0 yg0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232481);
        String str = l17Var.c;
        int i = l17Var.C;
        if (str != null) {
            yg0Var.p(str, null, drawable);
        } else if (l17Var.I != null) {
            yg0Var.s(l17Var.J, l17Var.K, true);
            if (l17Var.d()) {
                kp8Var.setVisibility(4);
                setContentDescription(uo6.M0(2131753915, null));
                StringBuilder l = bxb.l(i, "thumb://", ":");
                l.append(l17Var.I);
                yg0Var.p(l.toString(), null, drawable);
            } else if (l17Var.b) {
                kp8Var.setVisibility(0);
                this.d.setText(cn.h0(l17Var.E, false, false));
                setContentDescription(uo6.M0(2131753886, null) + ", " + uo6.z(l17Var.E));
                yg0Var.p("vthumb://" + i + ":" + l17Var.I, null, drawable);
            } else {
                kp8Var.setVisibility(4);
                setContentDescription(uo6.M0(2131753901, null));
                StringBuilder l2 = bxb.l(i, "thumb://", ":");
                l2.append(l17Var.I);
                yg0Var.p(l2.toString(), null, drawable);
            }
        } else {
            yg0Var.setImageDrawable(drawable);
        }
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(p17 p17Var) {
        yg0 yg0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232481);
        TLRPC.PhotoSize photoSize = p17Var.M;
        if (photoSize != null) {
            yg0Var.m(tz5.i(photoSize, p17Var.K), null, drawable, p17Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = p17Var.L;
        if (photoSize2 != null) {
            yg0Var.m(tz5.i(photoSize2, p17Var.K), "80_80", drawable, p17Var);
            return;
        }
        String str = p17Var.c;
        if (str != null) {
            yg0Var.p(str, null, drawable);
            return;
        }
        String str2 = p17Var.D;
        if (str2 != null && str2.length() > 0) {
            yg0Var.p(p17Var.D, null, drawable);
        } else if (qh7.i3(p17Var.J)) {
            yg0Var.m(tz5.c(mk4.y(p17Var.J.thumbs, 320, false, null, false), p17Var.J), null, drawable, p17Var);
        } else {
            yg0Var.setImageDrawable(drawable);
        }
    }
}
