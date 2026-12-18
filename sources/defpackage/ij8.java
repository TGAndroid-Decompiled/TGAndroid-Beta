package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class ij8 extends FrameLayout implements c6c {
    public final TextView a;
    public y2c b;
    public final pm c;
    public final jj8 d;

    public ij8(jj8 jj8Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = jj8Var;
        int i3 = j6c.X5;
        qj8 qj8Var = jj8Var.t0;
        m7c.h(i3, qj8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        m7c.X(textView, j6c.A6, qj8Var.getResourceProvider());
        boolean z = jj8Var.q0;
        boolean z2 = qj8Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752272;
            } else {
                i2 = 2131743252;
            }
            textView.setText(on6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752285;
            } else {
                i = 2131743255;
            }
            textView.setText(on6.M0(i, null));
        }
        addView(textView, zdf.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new pm(cm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        vo7 vo7Var;
        uo7 d;
        int i2;
        f6c f6cVar;
        f6c f6cVar2;
        f6c f6cVar3;
        f6c f6cVar4;
        jj8 jj8Var = this.d;
        qj8 qj8Var = jj8Var.t0;
        int i3 = jj8Var.h;
        if (i3 < 0) {
            int i4 = j6c.m8;
            if (cm.B(qj8Var.getThemedColor(i4)) > 0.8f) {
                int i5 = j6c.h6;
                f6cVar4 = ((e) qj8Var).resourceProvider;
                return j6c.u0(i5, f6cVar4);
            } else if (cm.B(qj8Var.getThemedColor(i4)) < 0.2f) {
                int i6 = j6c.u8;
                f6cVar3 = ((e) qj8Var).resourceProvider;
                return j6c.p1(0.5f, j6c.u0(i6, f6cVar3));
            } else {
                int i7 = j6c.X5;
                f6cVar = ((e) qj8Var).resourceProvider;
                int u0 = j6c.u0(i7, f6cVar);
                f6cVar2 = ((e) qj8Var).resourceProvider;
                return j6c.s(u0, j6c.p1(0.7f, qj8.H0(j6c.u0(i4, f6cVar2))));
            }
        } else if (i3 < 7) {
            return qj8Var.getThemedColor(j6c.l8[i3]);
        } else {
            if (jj8Var.q0) {
                i2 = ((e) qj8Var).currentAccount;
                vo7Var = ep7.s1(i2).K3;
            } else {
                i = ((e) qj8Var).currentAccount;
                vo7Var = ep7.s1(i).L3;
            }
            if (vo7Var != null && (d = vo7Var.d(jj8Var.h)) != null) {
                return d.f();
            }
            return qj8Var.getThemedColor(j6c.l8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        jj8 jj8Var = this.d;
        long j = jj8Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        pm pmVar = this.c;
        if (i2 != 0) {
            pmVar.j(j, z);
            this.b = null;
            return;
        }
        pmVar.g(null, z);
        if (this.b == null) {
            if (jj8Var.t0.a) {
                i = 2131752271;
            } else {
                i = 2131743251;
            }
            this.b = new y2c(on6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = on6.a0;
        pm pmVar = this.c;
        if (z) {
            width = cm.M(21.0f);
        } else {
            width = (getWidth() - pmVar.s) - cm.M(21.0f);
        }
        int height = getHeight();
        int i = pmVar.s;
        int i2 = pmVar.s;
        int i3 = (height - i) / 2;
        if (on6.a0) {
            width2 = cm.M(21.0f) + i2;
        } else {
            width2 = getWidth() - cm.M(21.0f);
        }
        pmVar.setBounds(width, i3, width2, (getHeight() + i2) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        pm pmVar = this.c;
        pmVar.k(valueOf);
        y2c y2cVar = this.b;
        if (y2cVar != null) {
            y2cVar.c((getMeasuredWidth() - this.b.j()) - cm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.t0.getThemedColor(j6c.k6), canvas);
        } else {
            pmVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        qj8 qj8Var = this.d.t0;
        setBackgroundColor(qj8Var.getThemedColor(j6c.X5));
        this.a.setTextColor(qj8Var.getThemedColor(j6c.A6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
