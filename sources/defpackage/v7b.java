package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class v7b extends o51 {
    public final im0 m0;
    public final RectF n0;
    public byte o0;
    public final l8b p0;
    public final ysb q0;
    public int r0;
    public boolean s0;

    public v7b(l8b l8bVar, ContextThemeWrapper contextThemeWrapper, ysb ysbVar, em0 em0Var) {
        super(ysbVar, contextThemeWrapper, false);
        this.n0 = new RectF();
        this.r0 = 8;
        this.q0 = ysbVar;
        this.p0 = l8bVar;
        this.m0 = new im0(em0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(gl.o());
        removeView(this.r);
        setForeground(ctb.Y(ctb.p1(0.08f, -1), 8, 8));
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
        i8b[] i8bVarArr;
        l8b l8bVar = this.p0;
        super.setAlpha((!l8bVar.E || (i8bVarArr = l8bVar.I) == null || i8bVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.o0 = (byte) 2;
        i(ve6.M0(2131752562, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.o0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        zn2 zn2Var = new zn2(2131231755, 0);
        zn2Var.c(gl.M(22.0f));
        zn2Var.r = gl.M(1.0f);
        zn2Var.s = gl.M(2.0f);
        zn2Var.H = 1.2f;
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ve6.M0(2131745400, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.o0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        zn2 zn2Var = new zn2(2131231734, 0);
        zn2Var.c(gl.M(20.0f));
        zn2Var.r = gl.M(-3.0f);
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ve6.M0(2131745398, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.o0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        zn2 zn2Var = new zn2(2131231765, 0);
        zn2Var.c(gl.M(20.0f));
        zn2Var.r = gl.M(-3.0f);
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ve6.M0(2131745397, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.r0 = i;
        setForeground(ctb.Y(ctb.v0(ctb.i6, this.q0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.o0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        zn2 zn2Var = new zn2(2131231735, 0);
        zn2Var.c(gl.M(20.0f));
        zn2Var.r = gl.M(-3.0f);
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ve6.M0(2131745396, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.o0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.o0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        zn2 zn2Var = new zn2(2131232550, 0);
        zn2Var.c(gl.M(20.0f));
        zn2Var.r = gl.M(-3.0f);
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ve6.M0(2131745394, null));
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
