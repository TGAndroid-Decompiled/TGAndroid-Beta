package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ah8 extends FrameLayout {
    public lf0 a;
    public FrameLayout b;
    public mi2 c;
    public TextView d;
    public zg8 e;
    public int f;
    public int h;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(jwb.W9, jwb.X9, jwb.V9);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
    }

    public void setImage(vt6 vt6Var) {
        zg8 zg8Var = this.e;
        lf0 lf0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232476);
        String str = vt6Var.c;
        int i = vt6Var.C;
        if (str != null) {
            lf0Var.p(str, null, drawable);
        } else if (vt6Var.I != null) {
            lf0Var.s(vt6Var.J, vt6Var.K, true);
            if (vt6Var.d()) {
                zg8Var.setVisibility(4);
                setContentDescription(jh6.M0(2131753947, null));
                StringBuilder m = gp9.m(i, "thumb://", ":");
                m.append(vt6Var.I);
                lf0Var.p(m.toString(), null, drawable);
            } else if (vt6Var.b) {
                zg8Var.setVisibility(0);
                this.d.setText(am.h0(vt6Var.E, false, false));
                setContentDescription(jh6.M0(2131753918, null) + ", " + jh6.z(vt6Var.E));
                lf0Var.p("vthumb://" + i + ":" + vt6Var.I, null, drawable);
            } else {
                zg8Var.setVisibility(4);
                setContentDescription(jh6.M0(2131753933, null));
                StringBuilder m2 = gp9.m(i, "thumb://", ":");
                m2.append(vt6Var.I);
                lf0Var.p(m2.toString(), null, drawable);
            }
        } else {
            lf0Var.setImageDrawable(drawable);
        }
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(zt6 zt6Var) {
        lf0 lf0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232476);
        TLRPC.PhotoSize photoSize = zt6Var.M;
        if (photoSize != null) {
            lf0Var.n(vs5.i(photoSize, zt6Var.K), null, drawable, zt6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = zt6Var.L;
        if (photoSize2 != null) {
            lf0Var.n(vs5.i(photoSize2, zt6Var.K), "80_80", drawable, zt6Var);
            return;
        }
        String str = zt6Var.c;
        if (str != null) {
            lf0Var.p(str, null, drawable);
            return;
        }
        String str2 = zt6Var.D;
        if (str2 != null && str2.length() > 0) {
            lf0Var.p(zt6Var.D, null, drawable);
        } else if (ca7.X2(zt6Var.J)) {
            lf0Var.n(vs5.c(gf4.x(zt6Var.J.thumbs, 320, false, null, false), zt6Var.J), null, drawable, zt6Var);
        } else {
            lf0Var.setImageDrawable(drawable);
        }
    }
}
