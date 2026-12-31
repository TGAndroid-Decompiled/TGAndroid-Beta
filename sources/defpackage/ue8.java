package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ue8 extends FrameLayout {
    public wf0 a;
    public FrameLayout b;
    public xg2 c;
    public TextView d;
    public te8 e;
    public int f;
    public int h;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(ave.Q9, ave.R9, ave.P9);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
    }

    public void setImage(ds6 ds6Var) {
        te8 te8Var = this.e;
        wf0 wf0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232481);
        String str = ds6Var.c;
        int i = ds6Var.C;
        if (str != null) {
            wf0Var.p(str, null, drawable);
        } else if (ds6Var.I != null) {
            wf0Var.s(ds6Var.J, ds6Var.K, true);
            if (ds6Var.d()) {
                te8Var.setVisibility(4);
                setContentDescription(rf6.M0(2131753915, null));
                StringBuilder n = loa.n(i, "thumb://", ":");
                n.append(ds6Var.I);
                wf0Var.p(n.toString(), null, drawable);
            } else if (ds6Var.b) {
                te8Var.setVisibility(0);
                this.d.setText(pm.h0(ds6Var.E, false, false));
                setContentDescription(rf6.M0(2131753886, null) + ", " + rf6.z(ds6Var.E));
                wf0Var.p("vthumb://" + i + ":" + ds6Var.I, null, drawable);
            } else {
                te8Var.setVisibility(4);
                setContentDescription(rf6.M0(2131753901, null));
                StringBuilder n2 = loa.n(i, "thumb://", ":");
                n2.append(ds6Var.I);
                wf0Var.p(n2.toString(), null, drawable);
            }
        } else {
            wf0Var.setImageDrawable(drawable);
        }
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(hs6 hs6Var) {
        wf0 wf0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232481);
        TLRPC.PhotoSize photoSize = hs6Var.M;
        if (photoSize != null) {
            wf0Var.n(tq5.j(photoSize, hs6Var.K), null, drawable, hs6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = hs6Var.L;
        if (photoSize2 != null) {
            wf0Var.n(tq5.j(photoSize2, hs6Var.K), "80_80", drawable, hs6Var);
            return;
        }
        String str = hs6Var.c;
        if (str != null) {
            wf0Var.p(str, null, drawable);
            return;
        }
        String str2 = hs6Var.D;
        if (str2 != null && str2.length() > 0) {
            wf0Var.p(hs6Var.D, null, drawable);
        } else if (z77.k3(hs6Var.J)) {
            wf0Var.n(tq5.d(le4.y(hs6Var.J.thumbs, 320, false, null, false), hs6Var.J), null, drawable, hs6Var);
        } else {
            wf0Var.setImageDrawable(drawable);
        }
    }
}
