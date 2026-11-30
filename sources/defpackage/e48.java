package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class e48 extends FrameLayout implements wq3 {
    public final TextView a;
    public final TextView b;
    public final de0 c;
    public final u59 d;
    public int e;
    public g2a f;
    public final int h;
    public final g48 n;

    public e48(g48 g48Var, Activity activity) {
        super(activity);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.n = g48Var;
        i = ((e) g48Var).currentAccount;
        this.h = yq3.q(i).k();
        this.d = new u59(this);
        de0 de0Var = new de0(activity);
        this.c = de0Var;
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(de0Var, rwe.d(48, 48.0f, i2 | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        vsb.X(textView, xrb.G6, null);
        tn8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (xd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView.setGravity(i3 | 16);
        boolean z = xd6.a0;
        if (z) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i9 = i4 | 48;
        if (z) {
            i5 = 21;
        } else {
            i5 = 81;
        }
        float f = i5;
        if (z) {
            i6 = 81;
        } else {
            i6 = 21;
        }
        addView(textView, rwe.d(-2, -2.0f, i9, f, 10.0f, i6, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        vsb.X(textView2, xrb.z6, null);
        textView2.setTextSize(1, 13.0f);
        if (xd6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = xd6.a0;
        int i10 = (z2 ? 5 : 3) | 48;
        if (z2) {
            i8 = 21;
        } else {
            i8 = 81;
        }
        addView(textView2, rwe.d(-2, -2.0f, i10, i8, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void A(boolean z) {
        a(false);
    }

    @Override
    public final void M(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String s = zc4.s(null, this.f);
        zc4.H(wec.t0);
        boolean exists = zc4.J(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        u59 u59Var = this.d;
        if (isEmpty) {
            u59Var.d(null, false, false);
            return;
        }
        g2a g2aVar = this.f;
        String str = g2aVar.c;
        float f = 0.0f;
        g48 g48Var = this.n;
        if (str != null) {
            if (g2aVar.d != null) {
                i4 = ((e) g48Var).currentAccount;
                yq3.q(i4).v(this);
                u59Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) g48Var).currentAccount;
            yq3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s2 = lp5.z().s(this.f.c);
            u59Var.d(getResources().getDrawable(2131231010), true, z);
            if (s2 != null) {
                f = s2.floatValue();
            }
            u59Var.e(false, f);
            invalidate();
        } else if (exists) {
            i2 = ((e) g48Var).currentAccount;
            yq3.q(i2).v(this);
            this.e = -1;
            u59Var.d(null, false, z);
            invalidate();
        } else {
            i = ((e) g48Var).currentAccount;
            yq3.q(i).a(s, null, this);
            this.e = 1;
            Float s3 = lp5.z().s(s);
            u59Var.d(getResources().getDrawable(2131231010), true, z);
            if (s3 != null) {
                f = s3.floatValue();
            }
            u59Var.e(z, f);
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.c) {
            this.d.a(canvas);
        }
        return drawChild;
    }

    @Override
    public int getObserverTag() {
        return this.h;
    }

    @Override
    public final void h(long j, long j2) {
        this.d.e(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.e != 1) {
            a(false);
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void l(long j, long j2) {
        this.d.e(true, Math.min(1.0f, ((float) j) / ((float) j2)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (xd6.a0) {
            M = 0.0f;
        } else {
            M = hl.M(20.0f);
        }
        float f = M;
        float measuredHeight = getMeasuredHeight() - 1;
        int measuredWidth = getMeasuredWidth();
        if (xd6.a0) {
            i = hl.M(20.0f);
        } else {
            i = 0;
        }
        canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, xrb.j0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        de0 de0Var = this.c;
        int measuredWidth = ((de0Var.getMeasuredWidth() - hl.M(24.0f)) / 2) + de0Var.getLeft();
        int measuredHeight = ((de0Var.getMeasuredHeight() - hl.M(24.0f)) / 2) + de0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, hl.M(24.0f) + measuredWidth, hl.M(24.0f) + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), tn8.E(64.0f, 1, 1073741824));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
