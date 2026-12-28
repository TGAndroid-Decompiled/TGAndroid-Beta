package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class s98 extends FrameLayout implements yt3 {
    public final TextView a;
    public final TextView b;
    public final cg0 c;
    public final ua9 d;
    public int e;
    public r6a f;
    public final int h;
    public final u98 n;

    public s98(u98 u98Var, Activity activity) {
        super(activity);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.n = u98Var;
        i = ((e) u98Var).currentAccount;
        this.h = au3.q(i).k();
        this.d = new ua9(this);
        cg0 cg0Var = new cg0(activity);
        this.c = cg0Var;
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(cg0Var, nqh.d(48, 48.0f, i2 | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        cke.X(textView, aje.A6, null);
        vs8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView.setGravity(i3 | 16);
        boolean z = ki6.a0;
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
        addView(textView, nqh.d(-2, -2.0f, i9, f, 10.0f, i6, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        cke.X(textView2, aje.t6, null);
        textView2.setTextSize(1, 13.0f);
        if (ki6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = ki6.a0;
        int i10 = (z2 ? 5 : 3) | 48;
        if (z2) {
            i8 = 21;
        } else {
            i8 = 81;
        }
        addView(textView2, nqh.d(-2, -2.0f, i10, i8, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void H(boolean z) {
        a(false);
    }

    @Override
    public final void T(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String t = og4.t(null, this.f);
        og4.I(b6f.w0);
        boolean exists = og4.L(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        ua9 ua9Var = this.d;
        if (isEmpty) {
            ua9Var.d(null, false, false);
            return;
        }
        r6a r6aVar = this.f;
        String str = r6aVar.c;
        float f = 0.0f;
        u98 u98Var = this.n;
        if (str != null) {
            if (r6aVar.d != null) {
                i4 = ((e) u98Var).currentAccount;
                au3.q(i4).v(this);
                ua9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) u98Var).currentAccount;
            au3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s = xt5.z().s(this.f.c);
            ua9Var.d(getResources().getDrawable(2131231011), true, z);
            if (s != null) {
                f = s.floatValue();
            }
            ua9Var.e(false, f);
            invalidate();
        } else if (exists) {
            i2 = ((e) u98Var).currentAccount;
            au3.q(i2).v(this);
            this.e = -1;
            ua9Var.d(null, false, z);
            invalidate();
        } else {
            i = ((e) u98Var).currentAccount;
            au3.q(i).a(t, null, this);
            this.e = 1;
            Float s2 = xt5.z().s(t);
            ua9Var.d(getResources().getDrawable(2131231011), true, z);
            if (s2 != null) {
                f = s2.floatValue();
            }
            ua9Var.e(z, f);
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
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void j(long j, long j2) {
        this.d.e(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.e != 1) {
            a(false);
        }
    }

    @Override
    public final void n(long j, long j2) {
        this.d.e(true, Math.min(1.0f, ((float) j) / ((float) j2)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (ki6.a0) {
            M = 0.0f;
        } else {
            M = nm.M(20.0f);
        }
        float f = M;
        float measuredHeight = getMeasuredHeight() - 1;
        int measuredWidth = getMeasuredWidth();
        if (ki6.a0) {
            i = nm.M(20.0f);
        } else {
            i = 0;
        }
        canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, aje.h0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        cg0 cg0Var = this.c;
        int measuredWidth = ((cg0Var.getMeasuredWidth() - nm.M(24.0f)) / 2) + cg0Var.getLeft();
        int measuredHeight = ((cg0Var.getMeasuredHeight() - nm.M(24.0f)) / 2) + cg0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, nm.M(24.0f) + measuredWidth, nm.M(24.0f) + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + 1, 1073741824));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
