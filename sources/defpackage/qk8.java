package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class qk8 extends FrameLayout implements hrd {
    public final TextView a;
    public eod b;
    public final nn c;
    public final rk8 d;

    public qk8(rk8 rk8Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = rk8Var;
        int i3 = ord.X5;
        yk8 yk8Var = rk8Var.t0;
        qsd.h(i3, yk8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        qsd.X(textView, ord.A6, yk8Var.getResourceProvider());
        boolean z = rk8Var.q0;
        boolean z2 = yk8Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752237;
            } else {
                i2 = 2131743179;
            }
            textView.setText(qo6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752250;
            } else {
                i = 2131743182;
            }
            textView.setText(qo6.M0(i, null));
        }
        addView(textView, tzg.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new nn(an.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        bq7 bq7Var;
        aq7 d;
        int i2;
        krd krdVar;
        krd krdVar2;
        krd krdVar3;
        krd krdVar4;
        rk8 rk8Var = this.d;
        yk8 yk8Var = rk8Var.t0;
        int i3 = rk8Var.h;
        if (i3 < 0) {
            int i4 = ord.m8;
            if (an.B(yk8Var.getThemedColor(i4)) > 0.8f) {
                int i5 = ord.h6;
                krdVar4 = ((e) yk8Var).resourceProvider;
                return ord.u0(i5, krdVar4);
            } else if (an.B(yk8Var.getThemedColor(i4)) < 0.2f) {
                int i6 = ord.u8;
                krdVar3 = ((e) yk8Var).resourceProvider;
                return ord.q1(0.5f, ord.u0(i6, krdVar3));
            } else {
                int i7 = ord.X5;
                krdVar = ((e) yk8Var).resourceProvider;
                int u0 = ord.u0(i7, krdVar);
                krdVar2 = ((e) yk8Var).resourceProvider;
                return ord.s(u0, ord.q1(0.7f, yk8.H0(ord.u0(i4, krdVar2))));
            }
        } else if (i3 < 7) {
            return yk8Var.getThemedColor(ord.l8[i3]);
        } else {
            if (rk8Var.q0) {
                i2 = ((e) yk8Var).currentAccount;
                bq7Var = kq7.w1(i2).K3;
            } else {
                i = ((e) yk8Var).currentAccount;
                bq7Var = kq7.w1(i).L3;
            }
            if (bq7Var != null && (d = bq7Var.d(rk8Var.h)) != null) {
                return d.f();
            }
            return yk8Var.getThemedColor(ord.l8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        rk8 rk8Var = this.d;
        long j = rk8Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        nn nnVar = this.c;
        if (i2 != 0) {
            nnVar.j(j, z);
            this.b = null;
            return;
        }
        nnVar.g(null, z);
        if (this.b == null) {
            if (rk8Var.t0.a) {
                i = 2131752236;
            } else {
                i = 2131743178;
            }
            this.b = new eod(qo6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = qo6.a0;
        nn nnVar = this.c;
        if (z) {
            width = an.M(21.0f);
        } else {
            width = (getWidth() - nnVar.s) - an.M(21.0f);
        }
        int height = getHeight();
        int i = nnVar.s;
        int i2 = nnVar.s;
        int i3 = (height - i) / 2;
        if (qo6.a0) {
            width2 = an.M(21.0f) + i2;
        } else {
            width2 = getWidth() - an.M(21.0f);
        }
        nnVar.setBounds(width, i3, width2, (getHeight() + i2) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        nn nnVar = this.c;
        nnVar.k(valueOf);
        eod eodVar = this.b;
        if (eodVar != null) {
            eodVar.c((getMeasuredWidth() - this.b.j()) - an.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.t0.getThemedColor(ord.k6), canvas);
        } else {
            nnVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        yk8 yk8Var = this.d.t0;
        setBackgroundColor(yk8Var.getThemedColor(ord.X5));
        this.a.setTextColor(yk8Var.getThemedColor(ord.A6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
