package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class vk8 extends FrameLayout implements e8c {
    public final TextView a;
    public z4c b;
    public final pn c;
    public final wk8 d;

    public vk8(wk8 wk8Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = wk8Var;
        int i3 = l8c.X5;
        dl8 dl8Var = wk8Var.t0;
        n9c.h(i3, dl8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        n9c.X(textView, l8c.A6, dl8Var.getResourceProvider());
        boolean z = wk8Var.q0;
        boolean z2 = dl8Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752237;
            } else {
                i2 = 2131743176;
            }
            textView.setText(xo6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752250;
            } else {
                i = 2131743179;
            }
            textView.setText(xo6.M0(i, null));
        }
        addView(textView, mgf.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new pn(cn.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        gq7 gq7Var;
        fq7 d;
        int i2;
        h8c h8cVar;
        h8c h8cVar2;
        h8c h8cVar3;
        h8c h8cVar4;
        wk8 wk8Var = this.d;
        dl8 dl8Var = wk8Var.t0;
        int i3 = wk8Var.h;
        if (i3 < 0) {
            int i4 = l8c.m8;
            if (cn.B(dl8Var.getThemedColor(i4)) > 0.8f) {
                int i5 = l8c.h6;
                h8cVar4 = ((e) dl8Var).resourceProvider;
                return l8c.u0(i5, h8cVar4);
            } else if (cn.B(dl8Var.getThemedColor(i4)) < 0.2f) {
                int i6 = l8c.u8;
                h8cVar3 = ((e) dl8Var).resourceProvider;
                return l8c.q1(0.5f, l8c.u0(i6, h8cVar3));
            } else {
                int i7 = l8c.X5;
                h8cVar = ((e) dl8Var).resourceProvider;
                int u0 = l8c.u0(i7, h8cVar);
                h8cVar2 = ((e) dl8Var).resourceProvider;
                return l8c.s(u0, l8c.q1(0.7f, dl8.H0(l8c.u0(i4, h8cVar2))));
            }
        } else if (i3 < 7) {
            return dl8Var.getThemedColor(l8c.l8[i3]);
        } else {
            if (wk8Var.q0) {
                i2 = ((e) dl8Var).currentAccount;
                gq7Var = pq7.v1(i2).K3;
            } else {
                i = ((e) dl8Var).currentAccount;
                gq7Var = pq7.v1(i).L3;
            }
            if (gq7Var != null && (d = gq7Var.d(wk8Var.h)) != null) {
                return d.f();
            }
            return dl8Var.getThemedColor(l8c.l8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        wk8 wk8Var = this.d;
        long j = wk8Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        pn pnVar = this.c;
        if (i2 != 0) {
            pnVar.j(j, z);
            this.b = null;
            return;
        }
        pnVar.g(null, z);
        if (this.b == null) {
            if (wk8Var.t0.a) {
                i = 2131752236;
            } else {
                i = 2131743175;
            }
            this.b = new z4c(xo6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = xo6.a0;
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
        if (xo6.a0) {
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
        z4c z4cVar = this.b;
        if (z4cVar != null) {
            z4cVar.c((getMeasuredWidth() - this.b.j()) - cn.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.t0.getThemedColor(l8c.k6), canvas);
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
        dl8 dl8Var = this.d.t0;
        setBackgroundColor(dl8Var.getThemedColor(l8c.X5));
        this.a.setTextColor(dl8Var.getThemedColor(l8c.A6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
