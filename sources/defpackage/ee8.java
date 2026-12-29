package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class ee8 extends FrameLayout implements rle {
    public final TextView a;
    public mie b;
    public final an c;
    public final fe8 d;

    public ee8(fe8 fe8Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = fe8Var;
        int i3 = yle.X5;
        ne8 ne8Var = fe8Var.t0;
        ane.h(i3, ne8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        ane.X(textView, yle.A6, ne8Var.getResourceProvider());
        boolean z = fe8Var.q0;
        boolean z2 = ne8Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752237;
            } else {
                i2 = 2131743145;
            }
            textView.setText(fj6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752250;
            } else {
                i = 2131743148;
            }
            textView.setText(fj6.M0(i, null));
        }
        addView(textView, euh.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new an(nm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        l01 l01Var;
        ck7 g;
        int i2;
        ule uleVar;
        ule uleVar2;
        ule uleVar3;
        ule uleVar4;
        fe8 fe8Var = this.d;
        ne8 ne8Var = fe8Var.t0;
        int i3 = fe8Var.h;
        if (i3 < 0) {
            int i4 = yle.m8;
            if (nm.B(ne8Var.getThemedColor(i4)) > 0.8f) {
                int i5 = yle.h6;
                uleVar4 = ((e) ne8Var).resourceProvider;
                return yle.u0(i5, uleVar4);
            } else if (nm.B(ne8Var.getThemedColor(i4)) < 0.2f) {
                int i6 = yle.u8;
                uleVar3 = ((e) ne8Var).resourceProvider;
                return yle.q1(0.5f, yle.u0(i6, uleVar3));
            } else {
                int i7 = yle.X5;
                uleVar = ((e) ne8Var).resourceProvider;
                int u0 = yle.u0(i7, uleVar);
                uleVar2 = ((e) ne8Var).resourceProvider;
                return yle.s(u0, yle.q1(0.7f, ne8.H0(yle.u0(i4, uleVar2))));
            }
        } else if (i3 < 7) {
            return ne8Var.getThemedColor(yle.l8[i3]);
        } else {
            if (fe8Var.q0) {
                i2 = ((e) ne8Var).currentAccount;
                l01Var = mk7.w1(i2).K3;
            } else {
                i = ((e) ne8Var).currentAccount;
                l01Var = mk7.w1(i).L3;
            }
            if (l01Var != null && (g = l01Var.g(fe8Var.h)) != null) {
                return g.f();
            }
            return ne8Var.getThemedColor(yle.l8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        fe8 fe8Var = this.d;
        long j = fe8Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        an anVar = this.c;
        if (i2 != 0) {
            anVar.j(j, z);
            this.b = null;
            return;
        }
        anVar.g(null, z);
        if (this.b == null) {
            if (fe8Var.t0.a) {
                i = 2131752236;
            } else {
                i = 2131743144;
            }
            this.b = new mie(fj6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = fj6.a0;
        an anVar = this.c;
        if (z) {
            width = nm.M(21.0f);
        } else {
            width = (getWidth() - anVar.s) - nm.M(21.0f);
        }
        int height = getHeight();
        int i = anVar.s;
        int i2 = anVar.s;
        int i3 = (height - i) / 2;
        if (fj6.a0) {
            width2 = nm.M(21.0f) + i2;
        } else {
            width2 = getWidth() - nm.M(21.0f);
        }
        anVar.setBounds(width, i3, width2, (getHeight() + i2) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        an anVar = this.c;
        anVar.k(valueOf);
        mie mieVar = this.b;
        if (mieVar != null) {
            mieVar.c((getMeasuredWidth() - this.b.j()) - nm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.t0.getThemedColor(yle.k6), canvas);
        } else {
            anVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        ne8 ne8Var = this.d.t0;
        setBackgroundColor(ne8Var.getThemedColor(yle.X5));
        this.a.setTextColor(ne8Var.getThemedColor(yle.A6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
