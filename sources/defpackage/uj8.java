package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class uj8 extends FrameLayout implements w6c {
    public final TextView a;
    public t3c b;
    public final pn c;
    public final vj8 d;

    public uj8(vj8 vj8Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = vj8Var;
        int i3 = d7c.X5;
        ck8 ck8Var = vj8Var.t0;
        f8c.h(i3, ck8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        f8c.X(textView, d7c.A6, ck8Var.getResourceProvider());
        boolean z = vj8Var.q0;
        boolean z2 = ck8Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752237;
            } else {
                i2 = 2131743179;
            }
            textView.setText(uo6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752250;
            } else {
                i = 2131743182;
            }
            textView.setText(uo6.M0(i, null));
        }
        addView(textView, eff.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new pn(cn.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        tp7 tp7Var;
        sp7 d;
        int i2;
        z6c z6cVar;
        z6c z6cVar2;
        z6c z6cVar3;
        z6c z6cVar4;
        vj8 vj8Var = this.d;
        ck8 ck8Var = vj8Var.t0;
        int i3 = vj8Var.h;
        if (i3 < 0) {
            int i4 = d7c.m8;
            if (cn.B(ck8Var.getThemedColor(i4)) > 0.8f) {
                int i5 = d7c.h6;
                z6cVar4 = ((e) ck8Var).resourceProvider;
                return d7c.u0(i5, z6cVar4);
            } else if (cn.B(ck8Var.getThemedColor(i4)) < 0.2f) {
                int i6 = d7c.u8;
                z6cVar3 = ((e) ck8Var).resourceProvider;
                return d7c.q1(0.5f, d7c.u0(i6, z6cVar3));
            } else {
                int i7 = d7c.X5;
                z6cVar = ((e) ck8Var).resourceProvider;
                int u0 = d7c.u0(i7, z6cVar);
                z6cVar2 = ((e) ck8Var).resourceProvider;
                return d7c.s(u0, d7c.q1(0.7f, ck8.H0(d7c.u0(i4, z6cVar2))));
            }
        } else if (i3 < 7) {
            return ck8Var.getThemedColor(d7c.l8[i3]);
        } else {
            if (vj8Var.q0) {
                i2 = ((e) ck8Var).currentAccount;
                tp7Var = cq7.w1(i2).K3;
            } else {
                i = ((e) ck8Var).currentAccount;
                tp7Var = cq7.w1(i).L3;
            }
            if (tp7Var != null && (d = tp7Var.d(vj8Var.h)) != null) {
                return d.f();
            }
            return ck8Var.getThemedColor(d7c.l8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        vj8 vj8Var = this.d;
        long j = vj8Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        pn pnVar = this.c;
        if (i2 != 0) {
            pnVar.j(j, z);
            this.b = null;
            return;
        }
        pnVar.g(null, z);
        if (this.b == null) {
            if (vj8Var.t0.a) {
                i = 2131752236;
            } else {
                i = 2131743178;
            }
            this.b = new t3c(uo6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = uo6.a0;
        pn pnVar = this.c;
        if (z) {
            width = cn.M(21.0f);
        } else {
            width = (getWidth() - pnVar.s) - cn.M(21.0f);
        }
        int height = getHeight();
        int i = pnVar.s;
        int i2 = pnVar.s;
        int i3 = (height - i) / 2;
        if (uo6.a0) {
            width2 = cn.M(21.0f) + i2;
        } else {
            width2 = getWidth() - cn.M(21.0f);
        }
        pnVar.setBounds(width, i3, width2, (getHeight() + i2) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        pn pnVar = this.c;
        pnVar.k(valueOf);
        t3c t3cVar = this.b;
        if (t3cVar != null) {
            t3cVar.c((getMeasuredWidth() - this.b.j()) - cn.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.t0.getThemedColor(d7c.k6), canvas);
        } else {
            pnVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        ck8 ck8Var = this.d.t0;
        setBackgroundColor(ck8Var.getThemedColor(d7c.X5));
        this.a.setTextColor(ck8Var.getThemedColor(d7c.A6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
