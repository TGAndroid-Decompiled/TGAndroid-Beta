package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class n98 extends FrameLayout implements tue {
    public final TextView a;
    public ore b;
    public final cn c;
    public final o98 d;

    public n98(o98 o98Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = o98Var;
        int i3 = ave.X5;
        w98 w98Var = o98Var.t0;
        bwe.h(i3, w98Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        bwe.X(textView, ave.A6, w98Var.getResourceProvider());
        boolean z = o98Var.q0;
        boolean z2 = w98Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752237;
            } else {
                i2 = 2131743143;
            }
            textView.setText(rf6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752250;
            } else {
                i = 2131743146;
            }
            textView.setText(rf6.M0(i, null));
        }
        addView(textView, g2i.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new cn(pm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        a01 a01Var;
        wf7 g;
        int i2;
        wue wueVar;
        wue wueVar2;
        wue wueVar3;
        wue wueVar4;
        o98 o98Var = this.d;
        w98 w98Var = o98Var.t0;
        int i3 = o98Var.h;
        if (i3 < 0) {
            int i4 = ave.m8;
            if (pm.B(w98Var.getThemedColor(i4)) > 0.8f) {
                int i5 = ave.h6;
                wueVar4 = ((e) w98Var).resourceProvider;
                return ave.u0(i5, wueVar4);
            } else if (pm.B(w98Var.getThemedColor(i4)) < 0.2f) {
                int i6 = ave.u8;
                wueVar3 = ((e) w98Var).resourceProvider;
                return ave.q1(0.5f, ave.u0(i6, wueVar3));
            } else {
                int i7 = ave.X5;
                wueVar = ((e) w98Var).resourceProvider;
                int u0 = ave.u0(i7, wueVar);
                wueVar2 = ((e) w98Var).resourceProvider;
                return ave.s(u0, ave.q1(0.7f, w98.H0(ave.u0(i4, wueVar2))));
            }
        } else if (i3 < 7) {
            return w98Var.getThemedColor(ave.l8[i3]);
        } else {
            if (o98Var.q0) {
                i2 = ((e) w98Var).currentAccount;
                a01Var = gg7.w1(i2).K3;
            } else {
                i = ((e) w98Var).currentAccount;
                a01Var = gg7.w1(i).L3;
            }
            if (a01Var != null && (g = a01Var.g(o98Var.h)) != null) {
                return g.f();
            }
            return w98Var.getThemedColor(ave.l8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        o98 o98Var = this.d;
        long j = o98Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        cn cnVar = this.c;
        if (i2 != 0) {
            cnVar.j(j, z);
            this.b = null;
            return;
        }
        cnVar.g(null, z);
        if (this.b == null) {
            if (o98Var.t0.a) {
                i = 2131752236;
            } else {
                i = 2131743142;
            }
            this.b = new ore(rf6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = rf6.a0;
        cn cnVar = this.c;
        if (z) {
            width = pm.M(21.0f);
        } else {
            width = (getWidth() - cnVar.s) - pm.M(21.0f);
        }
        int height = getHeight();
        int i = cnVar.s;
        int i2 = cnVar.s;
        int i3 = (height - i) / 2;
        if (rf6.a0) {
            width2 = pm.M(21.0f) + i2;
        } else {
            width2 = getWidth() - pm.M(21.0f);
        }
        cnVar.setBounds(width, i3, width2, (getHeight() + i2) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        cn cnVar = this.c;
        cnVar.k(valueOf);
        ore oreVar = this.b;
        if (oreVar != null) {
            oreVar.c((getMeasuredWidth() - this.b.j()) - pm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.t0.getThemedColor(ave.k6), canvas);
        } else {
            cnVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        w98 w98Var = this.d.t0;
        setBackgroundColor(w98Var.getThemedColor(ave.X5));
        this.a.setTextColor(w98Var.getThemedColor(ave.A6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
