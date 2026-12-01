package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class j58 extends FrameLayout implements qr3 {
    public final TextView a;
    public final TextView b;
    public final ne0 c;
    public final y69 d;
    public int e;
    public j3a f;
    public final int h;
    public final l58 n;

    public j58(l58 l58Var, Activity activity) {
        super(activity);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.n = l58Var;
        i = ((e) l58Var).currentAccount;
        this.h = sr3.q(i).k();
        this.d = new y69(this);
        ne0 ne0Var = new ne0(activity);
        this.c = ne0Var;
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(ne0Var, vxe.d(48, 48.0f, i2 | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        cub.X(textView, etb.G6, null);
        zo8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView.setGravity(i3 | 16);
        boolean z = ue6.a0;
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
        addView(textView, vxe.d(-2, -2.0f, i9, f, 10.0f, i6, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        cub.X(textView2, etb.z6, null);
        textView2.setTextSize(1, 13.0f);
        if (ue6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = ue6.a0;
        int i10 = (z2 ? 5 : 3) | 48;
        if (z2) {
            i8 = 21;
        } else {
            i8 = 81;
        }
        addView(textView2, vxe.d(-2, -2.0f, i10, i8, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void B(boolean z) {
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
        String s = ud4.s(null, this.f);
        ud4.H(dgc.t0);
        boolean exists = ud4.J(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        y69 y69Var = this.d;
        if (isEmpty) {
            y69Var.d(null, false, false);
            return;
        }
        j3a j3aVar = this.f;
        String str = j3aVar.c;
        float f = 0.0f;
        l58 l58Var = this.n;
        if (str != null) {
            if (j3aVar.d != null) {
                i4 = ((e) l58Var).currentAccount;
                sr3.q(i4).v(this);
                y69Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) l58Var).currentAccount;
            sr3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s2 = hq5.z().s(this.f.c);
            y69Var.d(getResources().getDrawable(2131231010), true, z);
            if (s2 != null) {
                f = s2.floatValue();
            }
            y69Var.e(false, f);
            invalidate();
        } else if (exists) {
            i2 = ((e) l58Var).currentAccount;
            sr3.q(i2).v(this);
            this.e = -1;
            y69Var.d(null, false, z);
            invalidate();
        } else {
            i = ((e) l58Var).currentAccount;
            sr3.q(i).a(s, null, this);
            this.e = 1;
            Float s3 = hq5.z().s(s);
            y69Var.d(getResources().getDrawable(2131231010), true, z);
            if (s3 != null) {
                f = s3.floatValue();
            }
            y69Var.e(z, f);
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
        if (ue6.a0) {
            M = 0.0f;
        } else {
            M = gl.M(20.0f);
        }
        float f = M;
        float measuredHeight = getMeasuredHeight() - 1;
        int measuredWidth = getMeasuredWidth();
        if (ue6.a0) {
            i = gl.M(20.0f);
        } else {
            i = 0;
        }
        canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, etb.j0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ne0 ne0Var = this.c;
        int measuredWidth = ((ne0Var.getMeasuredWidth() - gl.M(24.0f)) / 2) + ne0Var.getLeft();
        int measuredHeight = ((ne0Var.getMeasuredHeight() - gl.M(24.0f)) / 2) + ne0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, gl.M(24.0f) + measuredWidth, gl.M(24.0f) + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), zo8.E(64.0f, 1, 1073741824));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
