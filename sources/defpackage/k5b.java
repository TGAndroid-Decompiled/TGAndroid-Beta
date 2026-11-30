package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class k5b extends d51 {
    public final xl0 m0;
    public final RectF n0;
    public byte o0;
    public final a6b p0;
    public final kqb q0;
    public int r0;
    public boolean s0;

    public k5b(a6b a6bVar, ContextThemeWrapper contextThemeWrapper, kqb kqbVar, tl0 tl0Var) {
        super(kqbVar, contextThemeWrapper, false);
        this.n0 = new RectF();
        this.r0 = 8;
        this.q0 = kqbVar;
        this.p0 = a6bVar;
        this.m0 = new xl0(tl0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(gl.o());
        removeView(this.r);
        setForeground(pqb.Y(pqb.p1(0.08f, -1), 8, 8));
        setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
    }

    @Override
    public void onDraw(Canvas canvas) {
        boolean z = this.i0;
        RectF rectF = this.n0;
        if (z) {
            float c = this.d.c() + getPaddingLeft() + getPaddingRight();
            rectF.set((getMeasuredWidth() - c) / 2.0f, 0.0f, (getMeasuredWidth() + c) / 2.0f, getMeasuredHeight());
        } else {
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.s0) {
            i = View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + ((int) this.d.c()), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public void setAlpha(float f) {
        x5b[] x5bVarArr;
        a6b a6bVar = this.p0;
        super.setAlpha((!a6bVar.E || (x5bVarArr = a6bVar.I) == null || x5bVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.o0 = (byte) 2;
        i(sc6.M0(2131752562, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.o0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        fn2 fn2Var = new fn2(2131231755, 0);
        fn2Var.c(gl.M(22.0f));
        fn2Var.r = gl.M(1.0f);
        fn2Var.s = gl.M(2.0f);
        fn2Var.H = 1.2f;
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) sc6.M0(2131745400, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.o0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        fn2 fn2Var = new fn2(2131231734, 0);
        fn2Var.c(gl.M(20.0f));
        fn2Var.r = gl.M(-3.0f);
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) sc6.M0(2131745398, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.o0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        fn2 fn2Var = new fn2(2131231765, 0);
        fn2Var.c(gl.M(20.0f));
        fn2Var.r = gl.M(-3.0f);
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) sc6.M0(2131745397, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.r0 = i;
        setForeground(pqb.Y(pqb.v0(pqb.i6, this.q0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.o0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        fn2 fn2Var = new fn2(2131231735, 0);
        fn2Var.c(gl.M(20.0f));
        fn2Var.r = gl.M(-3.0f);
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) sc6.M0(2131745396, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.o0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.o0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        fn2 fn2Var = new fn2(2131232550, 0);
        fn2Var.c(gl.M(20.0f));
        fn2Var.r = gl.M(-3.0f);
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) sc6.M0(2131745394, null));
        i(spannableStringBuilder, z, true);
    }

    @Override
    public void setVisibility(int i) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setVisibility(8);
        } else {
            super.setVisibility(i);
        }
    }
}
