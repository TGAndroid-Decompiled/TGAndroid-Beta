package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class sc8 extends FrameLayout implements zxb {
    public final TextView a;
    public xub b;
    public final om c;
    public final tc8 d;

    public sc8(tc8 tc8Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = tc8Var;
        int i3 = gyb.X5;
        ad8 ad8Var = tc8Var.q0;
        izb.h(i3, ad8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        izb.X(textView, gyb.A6, ad8Var.getResourceProvider());
        boolean z = tc8Var.n0;
        boolean z2 = ad8Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752272;
            } else {
                i2 = 2131743288;
            }
            textView.setText(ki6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752285;
            } else {
                i = 2131743291;
            }
            textView.setText(ki6.M0(i, null));
        }
        addView(textView, l3f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new om(bm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        ej7 ej7Var;
        dj7 d;
        int i2;
        cyb cybVar;
        cyb cybVar2;
        cyb cybVar3;
        cyb cybVar4;
        tc8 tc8Var = this.d;
        ad8 ad8Var = tc8Var.q0;
        int i3 = tc8Var.h;
        if (i3 < 0) {
            int i4 = gyb.m8;
            if (bm.B(ad8Var.getThemedColor(i4)) > 0.8f) {
                int i5 = gyb.h6;
                cybVar4 = ((e) ad8Var).resourceProvider;
                return gyb.u0(i5, cybVar4);
            } else if (bm.B(ad8Var.getThemedColor(i4)) < 0.2f) {
                int i6 = gyb.u8;
                cybVar3 = ((e) ad8Var).resourceProvider;
                return gyb.p1(0.5f, gyb.u0(i6, cybVar3));
            } else {
                int i7 = gyb.X5;
                cybVar = ((e) ad8Var).resourceProvider;
                int u0 = gyb.u0(i7, cybVar);
                cybVar2 = ((e) ad8Var).resourceProvider;
                return gyb.s(u0, gyb.p1(0.7f, ad8.A0(gyb.u0(i4, cybVar2))));
            }
        } else if (i3 < 7) {
            return ad8Var.getThemedColor(gyb.l8[i3]);
        } else {
            if (tc8Var.n0) {
                i2 = ((e) ad8Var).currentAccount;
                ej7Var = oj7.s1(i2).H3;
            } else {
                i = ((e) ad8Var).currentAccount;
                ej7Var = oj7.s1(i).I3;
            }
            if (ej7Var != null && (d = ej7Var.d(tc8Var.h)) != null) {
                return d.f();
            }
            return ad8Var.getThemedColor(gyb.l8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        tc8 tc8Var = this.d;
        long j = tc8Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar = this.c;
        if (i2 != 0) {
            omVar.j(j, z);
            this.b = null;
            return;
        }
        omVar.g(null, z);
        if (this.b == null) {
            if (tc8Var.q0.a) {
                i = 2131752271;
            } else {
                i = 2131743287;
            }
            this.b = new xub(ki6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = ki6.a0;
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
        if (ki6.a0) {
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
        xub xubVar = this.b;
        if (xubVar != null) {
            xubVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(gyb.k6), canvas);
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
        ad8 ad8Var = this.d.q0;
        setBackgroundColor(ad8Var.getThemedColor(gyb.X5));
        this.a.setTextColor(ad8Var.getThemedColor(gyb.A6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
