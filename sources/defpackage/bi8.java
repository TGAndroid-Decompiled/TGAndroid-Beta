package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class bi8 extends FrameLayout {
    public mf0 a;
    public FrameLayout b;
    public yi2 c;
    public TextView d;
    public ai8 e;
    public int f;
    public int h;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(vxb.Q9, vxb.R9, vxb.P9);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
    }

    public void setImage(qu6 qu6Var) {
        ai8 ai8Var = this.e;
        mf0 mf0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232476);
        String str = qu6Var.c;
        int i = qu6Var.C;
        if (str != null) {
            mf0Var.p(str, null, drawable);
        } else if (qu6Var.I != null) {
            mf0Var.s(qu6Var.J, qu6Var.K, true);
            if (qu6Var.d()) {
                ai8Var.setVisibility(4);
                setContentDescription(fi6.M0(2131753947, null));
                StringBuilder l = ms9.l(i, "thumb://", ":");
                l.append(qu6Var.I);
                mf0Var.p(l.toString(), null, drawable);
            } else if (qu6Var.b) {
                ai8Var.setVisibility(0);
                this.d.setText(bm.h0(qu6Var.E, false, false));
                setContentDescription(fi6.M0(2131753918, null) + ", " + fi6.z(qu6Var.E));
                mf0Var.p("vthumb://" + i + ":" + qu6Var.I, null, drawable);
            } else {
                ai8Var.setVisibility(4);
                setContentDescription(fi6.M0(2131753933, null));
                StringBuilder l2 = ms9.l(i, "thumb://", ":");
                l2.append(qu6Var.I);
                mf0Var.p(l2.toString(), null, drawable);
            }
        } else {
            mf0Var.setImageDrawable(drawable);
        }
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(uu6 uu6Var) {
        mf0 mf0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232476);
        TLRPC.PhotoSize photoSize = uu6Var.M;
        if (photoSize != null) {
            mf0Var.n(qt5.i(photoSize, uu6Var.K), null, drawable, uu6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = uu6Var.L;
        if (photoSize2 != null) {
            mf0Var.n(qt5.i(photoSize2, uu6Var.K), "80_80", drawable, uu6Var);
            return;
        }
        String str = uu6Var.c;
        if (str != null) {
            mf0Var.p(str, null, drawable);
            return;
        }
        String str2 = uu6Var.D;
        if (str2 != null && str2.length() > 0) {
            mf0Var.p(uu6Var.D, null, drawable);
        } else if (xa7.Y2(uu6Var.J)) {
            mf0Var.n(qt5.c(uf4.x(uu6Var.J.thumbs, 320, false, null, false), uu6Var.J), null, drawable, uu6Var);
        } else {
            mf0Var.setImageDrawable(drawable);
        }
    }
}
