package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class hb8 extends FrameLayout implements mt3 {
    public final TextView a;
    public final TextView b;
    public final mf0 c;
    public final hd9 d;
    public int e;
    public i9a f;
    public final int h;
    public final jb8 n;

    public hb8(jb8 jb8Var, Activity activity) {
        super(activity);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.n = jb8Var;
        i = ((e) jb8Var).currentAccount;
        this.h = ot3.q(i).k();
        this.d = new hd9(this);
        mf0 mf0Var = new mf0(activity);
        this.c = mf0Var;
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(mf0Var, n6f.d(48, 48.0f, i2 | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        r1c.X(textView, p0c.A6, null);
        vu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView.setGravity(i3 | 16);
        boolean z = wi6.a0;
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
        addView(textView, n6f.d(-2, -2.0f, i9, f, 10.0f, i6, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        r1c.X(textView2, p0c.t6, null);
        textView2.setTextSize(1, 13.0f);
        if (wi6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = wi6.a0;
        int i10 = (z2 ? 5 : 3) | 48;
        if (z2) {
            i8 = 21;
        } else {
            i8 = 81;
        }
        addView(textView2, n6f.d(-2, -2.0f, i10, i8, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void C(boolean z) {
        a(false);
    }

    @Override
    public final void N(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String t = uf4.t(null, this.f);
        uf4.I(znc.t0);
        boolean exists = uf4.L(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        hd9 hd9Var = this.d;
        if (isEmpty) {
            hd9Var.d(null, false, false);
            return;
        }
        i9a i9aVar = this.f;
        String str = i9aVar.c;
        float f = 0.0f;
        jb8 jb8Var = this.n;
        if (str != null) {
            if (i9aVar.d != null) {
                i4 = ((e) jb8Var).currentAccount;
                ot3.q(i4).v(this);
                hd9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) jb8Var).currentAccount;
            ot3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s = fu5.z().s(this.f.c);
            hd9Var.d(getResources().getDrawable(2131231010), true, z);
            if (s != null) {
                f = s.floatValue();
            }
            hd9Var.e(false, f);
            invalidate();
        } else if (exists) {
            i2 = ((e) jb8Var).currentAccount;
            ot3.q(i2).v(this);
            this.e = -1;
            hd9Var.d(null, false, z);
            invalidate();
        } else {
            i = ((e) jb8Var).currentAccount;
            ot3.q(i).a(t, null, this);
            this.e = 1;
            Float s2 = fu5.z().s(t);
            hd9Var.d(getResources().getDrawable(2131231010), true, z);
            if (s2 != null) {
                f = s2.floatValue();
            }
            hd9Var.e(z, f);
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
        if (wi6.a0) {
            M = 0.0f;
        } else {
            M = bm.M(20.0f);
        }
        float f = M;
        float measuredHeight = getMeasuredHeight() - 1;
        int measuredWidth = getMeasuredWidth();
        if (wi6.a0) {
            i = bm.M(20.0f);
        } else {
            i = 0;
        }
        canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, p0c.h0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        mf0 mf0Var = this.c;
        int measuredWidth = ((mf0Var.getMeasuredWidth() - bm.M(24.0f)) / 2) + mf0Var.getLeft();
        int measuredHeight = ((mf0Var.getMeasuredHeight() - bm.M(24.0f)) / 2) + mf0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, bm.M(24.0f) + measuredWidth, bm.M(24.0f) + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + 1, 1073741824));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
