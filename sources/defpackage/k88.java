package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class k88 extends FrameLayout implements ss3 {
    public final TextView a;
    public final TextView b;
    public final lf0 c;
    public final ea9 d;
    public int e;
    public d6a f;
    public final int h;
    public final m88 n;

    public k88(m88 m88Var, Activity activity) {
        super(activity);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.n = m88Var;
        i = ((e) m88Var).currentAccount;
        this.h = us3.q(i).k();
        this.d = new ea9(this);
        lf0 lf0Var = new lf0(activity);
        this.c = lf0Var;
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(lf0Var, b1f.d(48, 48.0f, i2 | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        hxb.X(textView, jwb.G6, null);
        zr8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (jh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView.setGravity(i3 | 16);
        boolean z = jh6.a0;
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
        addView(textView, b1f.d(-2, -2.0f, i9, f, 10.0f, i6, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        hxb.X(textView2, jwb.z6, null);
        textView2.setTextSize(1, 13.0f);
        if (jh6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = jh6.a0;
        int i10 = (z2 ? 5 : 3) | 48;
        if (z2) {
            i8 = 21;
        } else {
            i8 = 81;
        }
        addView(textView2, b1f.d(-2, -2.0f, i10, i8, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void C(boolean z) {
        a(false);
    }

    @Override
    public final void O(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String s = gf4.s(null, this.f);
        gf4.H(djc.t0);
        boolean exists = gf4.K(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        ea9 ea9Var = this.d;
        if (isEmpty) {
            ea9Var.d(null, false, false);
            return;
        }
        d6a d6aVar = this.f;
        String str = d6aVar.c;
        float f = 0.0f;
        m88 m88Var = this.n;
        if (str != null) {
            if (d6aVar.d != null) {
                i4 = ((e) m88Var).currentAccount;
                us3.q(i4).v(this);
                ea9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) m88Var).currentAccount;
            us3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s2 = us5.z().s(this.f.c);
            ea9Var.d(getResources().getDrawable(2131231010), true, z);
            if (s2 != null) {
                f = s2.floatValue();
            }
            ea9Var.e(false, f);
            invalidate();
        } else if (exists) {
            i2 = ((e) m88Var).currentAccount;
            us3.q(i2).v(this);
            this.e = -1;
            ea9Var.d(null, false, z);
            invalidate();
        } else {
            i = ((e) m88Var).currentAccount;
            us3.q(i).a(s, null, this);
            this.e = 1;
            Float s3 = us5.z().s(s);
            ea9Var.d(getResources().getDrawable(2131231010), true, z);
            if (s3 != null) {
                f = s3.floatValue();
            }
            ea9Var.e(z, f);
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
    public final void m(long j, long j2) {
        this.d.e(true, Math.min(1.0f, ((float) j) / ((float) j2)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (jh6.a0) {
            M = 0.0f;
        } else {
            M = am.M(20.0f);
        }
        float f = M;
        float measuredHeight = getMeasuredHeight() - 1;
        int measuredWidth = getMeasuredWidth();
        if (jh6.a0) {
            i = am.M(20.0f);
        } else {
            i = 0;
        }
        canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, jwb.j0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        lf0 lf0Var = this.c;
        int measuredWidth = ((lf0Var.getMeasuredWidth() - am.M(24.0f)) / 2) + lf0Var.getLeft();
        int measuredHeight = ((lf0Var.getMeasuredHeight() - am.M(24.0f)) / 2) + lf0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, am.M(24.0f) + measuredWidth, am.M(24.0f) + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), zr8.B(64.0f, 1, 1073741824));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
