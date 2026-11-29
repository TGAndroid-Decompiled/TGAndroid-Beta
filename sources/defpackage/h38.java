package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class h38 extends FrameLayout implements qr3 {
    public final TextView a;
    public final TextView b;
    public final df0 c;
    public final v49 d;
    public int e;
    public h1a f;
    public final int h;
    public final j38 n;

    public h38(j38 j38Var, Activity activity) {
        super(activity);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.n = j38Var;
        i = ((e) j38Var).currentAccount;
        this.h = sr3.q(i).k();
        this.d = new v49(this);
        df0 df0Var = new df0(activity);
        this.c = df0Var;
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(df0Var, dve.d(48, 48.0f, i2 | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        asb.X(textView, brb.G6, null);
        um8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView.setGravity(i3 | 16);
        boolean z = nd6.a0;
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
        addView(textView, dve.d(-2, -2.0f, i9, f, 10.0f, i6, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        asb.X(textView2, brb.z6, null);
        textView2.setTextSize(1, 13.0f);
        if (nd6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = nd6.a0;
        int i10 = (z2 ? 5 : 3) | 48;
        if (z2) {
            i8 = 21;
        } else {
            i8 = 81;
        }
        addView(textView2, dve.d(-2, -2.0f, i10, i8, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void A(boolean z) {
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
        String r = ad4.r(null, this.f);
        ad4.G(aec.t0);
        boolean exists = ad4.I(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(r);
        v49 v49Var = this.d;
        if (isEmpty) {
            v49Var.d(null, false, false);
            return;
        }
        h1a h1aVar = this.f;
        String str = h1aVar.c;
        float f = 0.0f;
        j38 j38Var = this.n;
        if (str != null) {
            if (h1aVar.d != null) {
                i4 = ((e) j38Var).currentAccount;
                sr3.q(i4).v(this);
                v49Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) j38Var).currentAccount;
            sr3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s = dp5.z().s(this.f.c);
            v49Var.d(getResources().getDrawable(2131231008), true, z);
            if (s != null) {
                f = s.floatValue();
            }
            v49Var.e(false, f);
            invalidate();
        } else if (exists) {
            i2 = ((e) j38Var).currentAccount;
            sr3.q(i2).v(this);
            this.e = -1;
            v49Var.d(null, false, z);
            invalidate();
        } else {
            i = ((e) j38Var).currentAccount;
            sr3.q(i).a(r, null, this);
            this.e = 1;
            Float s2 = dp5.z().s(r);
            v49Var.d(getResources().getDrawable(2131231008), true, z);
            if (s2 != null) {
                f = s2.floatValue();
            }
            v49Var.e(z, f);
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
        float L;
        int i;
        if (nd6.a0) {
            L = 0.0f;
        } else {
            L = hm.L(20.0f);
        }
        float f = L;
        float measuredHeight = getMeasuredHeight() - 1;
        int measuredWidth = getMeasuredWidth();
        if (nd6.a0) {
            i = hm.L(20.0f);
        } else {
            i = 0;
        }
        canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        df0 df0Var = this.c;
        int measuredWidth = ((df0Var.getMeasuredWidth() - hm.L(24.0f)) / 2) + df0Var.getLeft();
        int measuredHeight = ((df0Var.getMeasuredHeight() - hm.L(24.0f)) / 2) + df0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, hm.L(24.0f) + measuredWidth, hm.L(24.0f) + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), um8.E(64.0f, 1, 1073741824));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
