package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class hi8 extends FrameLayout {
    public mf0 a;
    public FrameLayout b;
    public yi2 c;
    public TextView d;
    public gi8 e;
    public int f;
    public int h;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(gyb.Q9, gyb.R9, gyb.P9);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
    }

    public void setImage(wu6 wu6Var) {
        gi8 gi8Var = this.e;
        mf0 mf0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232476);
        String str = wu6Var.c;
        int i = wu6Var.C;
        if (str != null) {
            mf0Var.p(str, null, drawable);
        } else if (wu6Var.I != null) {
            mf0Var.s(wu6Var.J, wu6Var.K, true);
            if (wu6Var.d()) {
                gi8Var.setVisibility(4);
                setContentDescription(ki6.M0(2131753947, null));
                StringBuilder l = ss9.l(i, "thumb://", ":");
                l.append(wu6Var.I);
                mf0Var.p(l.toString(), null, drawable);
            } else if (wu6Var.b) {
                gi8Var.setVisibility(0);
                this.d.setText(bm.h0(wu6Var.E, false, false));
                setContentDescription(ki6.M0(2131753918, null) + ", " + ki6.z(wu6Var.E));
                mf0Var.p("vthumb://" + i + ":" + wu6Var.I, null, drawable);
            } else {
                gi8Var.setVisibility(4);
                setContentDescription(ki6.M0(2131753933, null));
                StringBuilder l2 = ss9.l(i, "thumb://", ":");
                l2.append(wu6Var.I);
                mf0Var.p(l2.toString(), null, drawable);
            }
        } else {
            mf0Var.setImageDrawable(drawable);
        }
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(av6 av6Var) {
        mf0 mf0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232476);
        TLRPC.PhotoSize photoSize = av6Var.M;
        if (photoSize != null) {
            mf0Var.n(vt5.i(photoSize, av6Var.K), null, drawable, av6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = av6Var.L;
        if (photoSize2 != null) {
            mf0Var.n(vt5.i(photoSize2, av6Var.K), "80_80", drawable, av6Var);
            return;
        }
        String str = av6Var.c;
        if (str != null) {
            mf0Var.p(str, null, drawable);
            return;
        }
        String str2 = av6Var.D;
        if (str2 != null && str2.length() > 0) {
            mf0Var.p(av6Var.D, null, drawable);
        } else if (db7.Y2(av6Var.J)) {
            mf0Var.n(vt5.c(xf4.x(av6Var.J.thumbs, 320, false, null, false), av6Var.J), null, drawable, av6Var);
        } else {
            mf0Var.setImageDrawable(drawable);
        }
    }
}
