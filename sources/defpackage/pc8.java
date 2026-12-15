package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class pc8 extends FrameLayout implements vxb {
    public final TextView a;
    public tub b;
    public final om c;
    public final qc8 d;

    public pc8(qc8 qc8Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = qc8Var;
        int i3 = cyb.X5;
        xc8 xc8Var = qc8Var.q0;
        ezb.h(i3, xc8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        ezb.X(textView, cyb.A6, xc8Var.getResourceProvider());
        boolean z = qc8Var.n0;
        boolean z2 = xc8Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752272;
            } else {
                i2 = 2131743288;
            }
            textView.setText(hi6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752285;
            } else {
                i = 2131743291;
            }
            textView.setText(hi6.M0(i, null));
        }
        addView(textView, h3f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new om(bm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        bj7 bj7Var;
        aj7 d;
        int i2;
        yxb yxbVar;
        yxb yxbVar2;
        yxb yxbVar3;
        yxb yxbVar4;
        qc8 qc8Var = this.d;
        xc8 xc8Var = qc8Var.q0;
        int i3 = qc8Var.h;
        if (i3 < 0) {
            int i4 = cyb.m8;
            if (bm.B(xc8Var.getThemedColor(i4)) > 0.8f) {
                int i5 = cyb.h6;
                yxbVar4 = ((e) xc8Var).resourceProvider;
                return cyb.u0(i5, yxbVar4);
            } else if (bm.B(xc8Var.getThemedColor(i4)) < 0.2f) {
                int i6 = cyb.u8;
                yxbVar3 = ((e) xc8Var).resourceProvider;
                return cyb.p1(0.5f, cyb.u0(i6, yxbVar3));
            } else {
                int i7 = cyb.X5;
                yxbVar = ((e) xc8Var).resourceProvider;
                int u0 = cyb.u0(i7, yxbVar);
                yxbVar2 = ((e) xc8Var).resourceProvider;
                return cyb.s(u0, cyb.p1(0.7f, xc8.A0(cyb.u0(i4, yxbVar2))));
            }
        } else if (i3 < 7) {
            return xc8Var.getThemedColor(cyb.l8[i3]);
        } else {
            if (qc8Var.n0) {
                i2 = ((e) xc8Var).currentAccount;
                bj7Var = lj7.s1(i2).H3;
            } else {
                i = ((e) xc8Var).currentAccount;
                bj7Var = lj7.s1(i).I3;
            }
            if (bj7Var != null && (d = bj7Var.d(qc8Var.h)) != null) {
                return d.f();
            }
            return xc8Var.getThemedColor(cyb.l8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        qc8 qc8Var = this.d;
        long j = qc8Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar = this.c;
        if (i2 != 0) {
            omVar.j(j, z);
            this.b = null;
            return;
        }
        omVar.g(null, z);
        if (this.b == null) {
            if (qc8Var.q0.a) {
                i = 2131752271;
            } else {
                i = 2131743287;
            }
            this.b = new tub(hi6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = hi6.a0;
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
        if (hi6.a0) {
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
        tub tubVar = this.b;
        if (tubVar != null) {
            tubVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(cyb.k6), canvas);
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
        xc8 xc8Var = this.d.q0;
        setBackgroundColor(xc8Var.getThemedColor(cyb.X5));
        this.a.setTextColor(xc8Var.getThemedColor(cyb.A6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
