package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class qc8 extends FrameLayout implements xxb {
    public final TextView a;
    public vub b;
    public final om c;
    public final rc8 d;

    public qc8(rc8 rc8Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = rc8Var;
        int i3 = eyb.X5;
        yc8 yc8Var = rc8Var.q0;
        gzb.h(i3, yc8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        gzb.X(textView, eyb.A6, yc8Var.getResourceProvider());
        boolean z = rc8Var.n0;
        boolean z2 = yc8Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752272;
            } else {
                i2 = 2131743288;
            }
            textView.setText(ii6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752285;
            } else {
                i = 2131743291;
            }
            textView.setText(ii6.M0(i, null));
        }
        addView(textView, j3f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new om(bm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        cj7 cj7Var;
        bj7 d;
        int i2;
        ayb aybVar;
        ayb aybVar2;
        ayb aybVar3;
        ayb aybVar4;
        rc8 rc8Var = this.d;
        yc8 yc8Var = rc8Var.q0;
        int i3 = rc8Var.h;
        if (i3 < 0) {
            int i4 = eyb.m8;
            if (bm.B(yc8Var.getThemedColor(i4)) > 0.8f) {
                int i5 = eyb.h6;
                aybVar4 = ((e) yc8Var).resourceProvider;
                return eyb.u0(i5, aybVar4);
            } else if (bm.B(yc8Var.getThemedColor(i4)) < 0.2f) {
                int i6 = eyb.u8;
                aybVar3 = ((e) yc8Var).resourceProvider;
                return eyb.p1(0.5f, eyb.u0(i6, aybVar3));
            } else {
                int i7 = eyb.X5;
                aybVar = ((e) yc8Var).resourceProvider;
                int u0 = eyb.u0(i7, aybVar);
                aybVar2 = ((e) yc8Var).resourceProvider;
                return eyb.s(u0, eyb.p1(0.7f, yc8.A0(eyb.u0(i4, aybVar2))));
            }
        } else if (i3 < 7) {
            return yc8Var.getThemedColor(eyb.l8[i3]);
        } else {
            if (rc8Var.n0) {
                i2 = ((e) yc8Var).currentAccount;
                cj7Var = mj7.s1(i2).H3;
            } else {
                i = ((e) yc8Var).currentAccount;
                cj7Var = mj7.s1(i).I3;
            }
            if (cj7Var != null && (d = cj7Var.d(rc8Var.h)) != null) {
                return d.f();
            }
            return yc8Var.getThemedColor(eyb.l8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        rc8 rc8Var = this.d;
        long j = rc8Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar = this.c;
        if (i2 != 0) {
            omVar.j(j, z);
            this.b = null;
            return;
        }
        omVar.g(null, z);
        if (this.b == null) {
            if (rc8Var.q0.a) {
                i = 2131752271;
            } else {
                i = 2131743287;
            }
            this.b = new vub(ii6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = ii6.a0;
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
        if (ii6.a0) {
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
        vub vubVar = this.b;
        if (vubVar != null) {
            vubVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(eyb.k6), canvas);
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
        yc8 yc8Var = this.d.q0;
        setBackgroundColor(yc8Var.getThemedColor(eyb.X5));
        this.a.setTextColor(yc8Var.getThemedColor(eyb.A6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
