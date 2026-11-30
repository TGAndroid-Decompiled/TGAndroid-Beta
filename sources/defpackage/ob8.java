package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ob8 extends FrameLayout {
    public de0 a;
    public FrameLayout b;
    public xg2 c;
    public TextView d;
    public nb8 e;
    public int f;
    public int h;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(pqb.W9, pqb.X9, pqb.V9);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
    }

    public void setImage(rp6 rp6Var) {
        nb8 nb8Var = this.e;
        de0 de0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232469);
        String str = rp6Var.c;
        int i = rp6Var.C;
        String str2 = rp6Var.I;
        if (str != null) {
            de0Var.p(str, null, drawable);
        } else if (str2 != null) {
            de0Var.s(rp6Var.J, rp6Var.K, true);
            if (rp6Var.d()) {
                nb8Var.setVisibility(4);
                setContentDescription(sc6.M0(2131753947, null));
                de0Var.p(a2f.d("thumb://", i, ":", str2), null, drawable);
            } else if (rp6Var.b) {
                nb8Var.setVisibility(0);
                this.d.setText(gl.h0(rp6Var.E, false, false));
                setContentDescription(sc6.M0(2131753918, null) + ", " + sc6.z(rp6Var.E));
                StringBuilder sb = new StringBuilder("vthumb://");
                sb.append(i);
                de0Var.p(b00.k(sb, ":", str2), null, drawable);
            } else {
                nb8Var.setVisibility(4);
                setContentDescription(sc6.M0(2131753933, null));
                de0Var.p(a2f.d("thumb://", i, ":", str2), null, drawable);
            }
        } else {
            de0Var.setImageDrawable(drawable);
        }
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(vp6 vp6Var) {
        de0 de0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232469);
        TLRPC.PhotoSize photoSize = vp6Var.M;
        if (photoSize != null) {
            de0Var.n(io5.i(photoSize, vp6Var.K), null, drawable, vp6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = vp6Var.L;
        if (photoSize2 != null) {
            de0Var.n(io5.i(photoSize2, vp6Var.K), "80_80", drawable, vp6Var);
            return;
        }
        String str = vp6Var.c;
        if (str != null) {
            de0Var.p(str, null, drawable);
            return;
        }
        String str2 = vp6Var.D;
        if (str2 != null && str2.length() > 0) {
            de0Var.p(vp6Var.D, null, drawable);
        } else if (y57.W2(vp6Var.J)) {
            de0Var.n(io5.c(tc4.x(vp6Var.J.thumbs, 320, false, null, false), vp6Var.J), null, drawable, vp6Var);
        } else {
            de0Var.setImageDrawable(drawable);
        }
    }
}
