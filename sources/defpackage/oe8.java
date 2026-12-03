package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class oe8 extends FrameLayout {
    public af0 a;
    public FrameLayout b;
    public di2 c;
    public TextView d;
    public ne8 e;
    public int f;
    public int h;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(wtb.W9, wtb.X9, wtb.V9);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
    }

    public void setImage(ks6 ks6Var) {
        ne8 ne8Var = this.e;
        af0 af0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232470);
        String str = ks6Var.c;
        int i = ks6Var.C;
        if (str != null) {
            af0Var.p(str, null, drawable);
        } else if (ks6Var.I != null) {
            af0Var.s(ks6Var.J, ks6Var.K, true);
            if (ks6Var.d()) {
                ne8Var.setVisibility(4);
                setContentDescription(of6.M0(2131753947, null));
                StringBuilder m = cn9.m(i, "thumb://", ":");
                m.append(ks6Var.I);
                af0Var.p(m.toString(), null, drawable);
            } else if (ks6Var.b) {
                ne8Var.setVisibility(0);
                this.d.setText(ol.h0(ks6Var.E, false, false));
                setContentDescription(of6.M0(2131753918, null) + ", " + of6.z(ks6Var.E));
                af0Var.p("vthumb://" + i + ":" + ks6Var.I, null, drawable);
            } else {
                ne8Var.setVisibility(4);
                setContentDescription(of6.M0(2131753933, null));
                StringBuilder m2 = cn9.m(i, "thumb://", ":");
                m2.append(ks6Var.I);
                af0Var.p(m2.toString(), null, drawable);
            }
        } else {
            af0Var.setImageDrawable(drawable);
        }
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(os6 os6Var) {
        af0 af0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232470);
        TLRPC.PhotoSize photoSize = os6Var.M;
        if (photoSize != null) {
            af0Var.n(cr5.i(photoSize, os6Var.K), null, drawable, os6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = os6Var.L;
        if (photoSize2 != null) {
            af0Var.n(cr5.i(photoSize2, os6Var.K), "80_80", drawable, os6Var);
            return;
        }
        String str = os6Var.c;
        if (str != null) {
            af0Var.p(str, null, drawable);
            return;
        }
        String str2 = os6Var.D;
        if (str2 != null && str2.length() > 0) {
            af0Var.p(os6Var.D, null, drawable);
        } else if (s87.W2(os6Var.J)) {
            af0Var.n(cr5.c(pe4.x(os6Var.J.thumbs, 320, false, null, false), os6Var.J), null, drawable, os6Var);
        } else {
            af0Var.setImageDrawable(drawable);
        }
    }
}
