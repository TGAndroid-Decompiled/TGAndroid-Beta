package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class jg8 extends FrameLayout implements zv3 {
    public final TextView a;
    public final TextView b;
    public final xf0 c;
    public final gi9 d;
    public int e;
    public dfa f;
    public final int h;
    public final lg8 n;

    public jg8(lg8 lg8Var, Activity activity) {
        super(activity);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.n = lg8Var;
        i = ((e) lg8Var).currentAccount;
        this.h = bw3.q(i).k();
        this.d = new gi9(this);
        xf0 xf0Var = new xf0(activity);
        this.c = xf0Var;
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(xf0Var, zdf.d(48, 48.0f, i2 | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        m7c.X(textView, j6c.A6, null);
        wz8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView.setGravity(i3 | 16);
        boolean z = on6.a0;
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
        addView(textView, zdf.d(-2, -2.0f, i9, f, 10.0f, i6, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        m7c.X(textView2, j6c.t6, null);
        textView2.setTextSize(1, 13.0f);
        if (on6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = on6.a0;
        int i10 = (z2 ? 5 : 3) | 48;
        if (z2) {
            i8 = 21;
        } else {
            i8 = 81;
        }
        addView(textView2, zdf.d(-2, -2.0f, i10, i8, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void F(boolean z) {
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
        String s = kj4.s(null, this.f);
        kj4.H(ztc.w0);
        boolean exists = kj4.K(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        gi9 gi9Var = this.d;
        if (isEmpty) {
            gi9Var.d(null, false, false);
            return;
        }
        dfa dfaVar = this.f;
        String str = dfaVar.c;
        float f = 0.0f;
        lg8 lg8Var = this.n;
        if (str != null) {
            if (dfaVar.d != null) {
                i4 = ((e) lg8Var).currentAccount;
                bw3.q(i4).v(this);
                gi9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) lg8Var).currentAccount;
            bw3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s2 = py5.z().s(this.f.c);
            gi9Var.d(getResources().getDrawable(2131231010), true, z);
            if (s2 != null) {
                f = s2.floatValue();
            }
            gi9Var.e(false, f);
            invalidate();
        } else if (exists) {
            i2 = ((e) lg8Var).currentAccount;
            bw3.q(i2).v(this);
            this.e = -1;
            gi9Var.d(null, false, z);
            invalidate();
        } else {
            i = ((e) lg8Var).currentAccount;
            bw3.q(i).a(s, null, this);
            this.e = 1;
            Float s3 = py5.z().s(s);
            gi9Var.d(getResources().getDrawable(2131231010), true, z);
            if (s3 != null) {
                f = s3.floatValue();
            }
            gi9Var.e(z, f);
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
        if (on6.a0) {
            M = 0.0f;
        } else {
            M = cm.M(20.0f);
        }
        float f = M;
        float measuredHeight = getMeasuredHeight() - 1;
        int measuredWidth = getMeasuredWidth();
        if (on6.a0) {
            i = cm.M(20.0f);
        } else {
            i = 0;
        }
        canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, j6c.h0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        xf0 xf0Var = this.c;
        int measuredWidth = ((xf0Var.getMeasuredWidth() - cm.M(24.0f)) / 2) + xf0Var.getLeft();
        int measuredHeight = ((xf0Var.getMeasuredHeight() - cm.M(24.0f)) / 2) + xf0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, cm.M(24.0f) + measuredWidth, cm.M(24.0f) + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(64.0f) + 1, 1073741824));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
