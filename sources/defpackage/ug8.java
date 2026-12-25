package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ug8 extends FrameLayout implements ex3 {
    public final TextView a;
    public final TextView b;
    public final yg0 c;
    public final aj9 d;
    public int e;
    public ufa f;
    public final int h;
    public final wg8 n;

    public ug8(wg8 wg8Var, Activity activity) {
        super(activity);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.n = wg8Var;
        i = ((e) wg8Var).currentAccount;
        this.h = gx3.q(i).k();
        this.d = new aj9(this);
        yg0 yg0Var = new yg0(activity);
        this.c = yg0Var;
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(yg0Var, eff.d(48, 48.0f, i2 | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        f8c.X(textView, d7c.A6, null);
        k09.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView.setGravity(i3 | 16);
        boolean z = uo6.a0;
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
        addView(textView, eff.d(-2, -2.0f, i9, f, 10.0f, i6, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        f8c.X(textView2, d7c.t6, null);
        textView2.setTextSize(1, 13.0f);
        if (uo6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = uo6.a0;
        int i10 = (z2 ? 5 : 3) | 48;
        if (z2) {
            i8 = 21;
        } else {
            i8 = 81;
        }
        addView(textView2, eff.d(-2, -2.0f, i10, i8, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void G(boolean z) {
        a(false);
    }

    @Override
    public final void S(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String t = mk4.t(null, this.f);
        mk4.I(yuc.w0);
        boolean exists = mk4.L(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        aj9 aj9Var = this.d;
        if (isEmpty) {
            aj9Var.d(null, false, false);
            return;
        }
        ufa ufaVar = this.f;
        String str = ufaVar.c;
        float f = 0.0f;
        wg8 wg8Var = this.n;
        if (str != null) {
            if (ufaVar.d != null) {
                i4 = ((e) wg8Var).currentAccount;
                gx3.q(i4).v(this);
                aj9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) wg8Var).currentAccount;
            gx3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s = sz5.z().s(this.f.c);
            aj9Var.d(getResources().getDrawable(2131231011), true, z);
            if (s != null) {
                f = s.floatValue();
            }
            aj9Var.e(false, f);
            invalidate();
        } else if (exists) {
            i2 = ((e) wg8Var).currentAccount;
            gx3.q(i2).v(this);
            this.e = -1;
            aj9Var.d(null, false, z);
            invalidate();
        } else {
            i = ((e) wg8Var).currentAccount;
            gx3.q(i).a(t, null, this);
            this.e = 1;
            Float s2 = sz5.z().s(t);
            aj9Var.d(getResources().getDrawable(2131231011), true, z);
            if (s2 != null) {
                f = s2.floatValue();
            }
            aj9Var.e(z, f);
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
    public final void i(long j, long j2) {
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
    public final void n(long j, long j2) {
        this.d.e(true, Math.min(1.0f, ((float) j) / ((float) j2)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (uo6.a0) {
            M = 0.0f;
        } else {
            M = cn.M(20.0f);
        }
        float f = M;
        float measuredHeight = getMeasuredHeight() - 1;
        int measuredWidth = getMeasuredWidth();
        if (uo6.a0) {
            i = cn.M(20.0f);
        } else {
            i = 0;
        }
        canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, d7c.h0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        yg0 yg0Var = this.c;
        int measuredWidth = ((yg0Var.getMeasuredWidth() - cn.M(24.0f)) / 2) + yg0Var.getLeft();
        int measuredHeight = ((yg0Var.getMeasuredHeight() - cn.M(24.0f)) / 2) + yg0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, cn.M(24.0f) + measuredWidth, cn.M(24.0f) + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + 1, 1073741824));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
