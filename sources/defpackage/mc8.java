package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class mc8 extends FrameLayout implements oxb {
    public final TextView a;
    public mub b;
    public final om c;
    public final nc8 d;

    public mc8(nc8 nc8Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = nc8Var;
        int i3 = vxb.X5;
        uc8 uc8Var = nc8Var.q0;
        xyb.h(i3, uc8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        xyb.X(textView, vxb.A6, uc8Var.getResourceProvider());
        boolean z = nc8Var.n0;
        boolean z2 = uc8Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752272;
            } else {
                i2 = 2131743288;
            }
            textView.setText(fi6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752285;
            } else {
                i = 2131743291;
            }
            textView.setText(fi6.M0(i, null));
        }
        addView(textView, x2f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new om(bm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        yi7 yi7Var;
        xi7 d;
        int i2;
        rxb rxbVar;
        rxb rxbVar2;
        rxb rxbVar3;
        rxb rxbVar4;
        nc8 nc8Var = this.d;
        uc8 uc8Var = nc8Var.q0;
        int i3 = nc8Var.h;
        if (i3 < 0) {
            int i4 = vxb.m8;
            if (bm.B(uc8Var.getThemedColor(i4)) > 0.8f) {
                int i5 = vxb.h6;
                rxbVar4 = ((e) uc8Var).resourceProvider;
                return vxb.u0(i5, rxbVar4);
            } else if (bm.B(uc8Var.getThemedColor(i4)) < 0.2f) {
                int i6 = vxb.u8;
                rxbVar3 = ((e) uc8Var).resourceProvider;
                return vxb.p1(0.5f, vxb.u0(i6, rxbVar3));
            } else {
                int i7 = vxb.X5;
                rxbVar = ((e) uc8Var).resourceProvider;
                int u0 = vxb.u0(i7, rxbVar);
                rxbVar2 = ((e) uc8Var).resourceProvider;
                return vxb.s(u0, vxb.p1(0.7f, uc8.A0(vxb.u0(i4, rxbVar2))));
            }
        } else if (i3 < 7) {
            return uc8Var.getThemedColor(vxb.l8[i3]);
        } else {
            if (nc8Var.n0) {
                i2 = ((e) uc8Var).currentAccount;
                yi7Var = ij7.s1(i2).H3;
            } else {
                i = ((e) uc8Var).currentAccount;
                yi7Var = ij7.s1(i).I3;
            }
            if (yi7Var != null && (d = yi7Var.d(nc8Var.h)) != null) {
                return d.f();
            }
            return uc8Var.getThemedColor(vxb.l8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        nc8 nc8Var = this.d;
        long j = nc8Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar = this.c;
        if (i2 != 0) {
            omVar.j(j, z);
            this.b = null;
            return;
        }
        omVar.g(null, z);
        if (this.b == null) {
            if (nc8Var.q0.a) {
                i = 2131752271;
            } else {
                i = 2131743287;
            }
            this.b = new mub(fi6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = fi6.a0;
        om omVar = this.c;
        if (z) {
            width = bm.M(21.0f);
        } else {
            width = (getWidth() - omVar.s) - bm.M(21.0f);
        }
        int height = getHeight();
        int i = omVar.s;
        int i2 = omVar.s;
        int i3 = (height - i) / 2;
        if (fi6.a0) {
            width2 = bm.M(21.0f) + i2;
        } else {
            width2 = getWidth() - bm.M(21.0f);
        }
        omVar.setBounds(width, i3, width2, (getHeight() + i2) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        om omVar = this.c;
        omVar.k(valueOf);
        mub mubVar = this.b;
        if (mubVar != null) {
            mubVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(vxb.k6), canvas);
        } else {
            omVar.draw(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        uc8 uc8Var = this.d.q0;
        setBackgroundColor(uc8Var.getThemedColor(vxb.X5));
        this.a.setTextColor(uc8Var.getThemedColor(vxb.A6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
