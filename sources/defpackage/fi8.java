package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class fi8 extends FrameLayout {
    public mf0 a;
    public FrameLayout b;
    public yi2 c;
    public TextView d;
    public ei8 e;
    public int f;
    public int h;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(eyb.Q9, eyb.R9, eyb.P9);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
    }

    public void setImage(uu6 uu6Var) {
        ei8 ei8Var = this.e;
        mf0 mf0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232476);
        String str = uu6Var.c;
        int i = uu6Var.C;
        if (str != null) {
            mf0Var.p(str, null, drawable);
        } else if (uu6Var.I != null) {
            mf0Var.s(uu6Var.J, uu6Var.K, true);
            if (uu6Var.d()) {
                ei8Var.setVisibility(4);
                setContentDescription(ii6.M0(2131753947, null));
                StringBuilder l = qs9.l(i, "thumb://", ":");
                l.append(uu6Var.I);
                mf0Var.p(l.toString(), null, drawable);
            } else if (uu6Var.b) {
                ei8Var.setVisibility(0);
                this.d.setText(bm.h0(uu6Var.E, false, false));
                setContentDescription(ii6.M0(2131753918, null) + ", " + ii6.z(uu6Var.E));
                mf0Var.p("vthumb://" + i + ":" + uu6Var.I, null, drawable);
            } else {
                ei8Var.setVisibility(4);
                setContentDescription(ii6.M0(2131753933, null));
                StringBuilder l2 = qs9.l(i, "thumb://", ":");
                l2.append(uu6Var.I);
                mf0Var.p(l2.toString(), null, drawable);
            }
        } else {
            mf0Var.setImageDrawable(drawable);
        }
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(yu6 yu6Var) {
        mf0 mf0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232476);
        TLRPC.PhotoSize photoSize = yu6Var.M;
        if (photoSize != null) {
            mf0Var.n(tt5.i(photoSize, yu6Var.K), null, drawable, yu6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = yu6Var.L;
        if (photoSize2 != null) {
            mf0Var.n(tt5.i(photoSize2, yu6Var.K), "80_80", drawable, yu6Var);
            return;
        }
        String str = yu6Var.c;
        if (str != null) {
            mf0Var.p(str, null, drawable);
            return;
        }
        String str2 = yu6Var.D;
        if (str2 != null && str2.length() > 0) {
            mf0Var.p(yu6Var.D, null, drawable);
        } else if (bb7.Y2(yu6Var.J)) {
            mf0Var.n(tt5.c(xf4.x(yu6Var.J.thumbs, 320, false, null, false), yu6Var.J), null, drawable, yu6Var);
        } else {
            mf0Var.setImageDrawable(drawable);
        }
    }
}
