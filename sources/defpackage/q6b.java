package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class q6b extends d51 {
    public final xl0 m0;
    public final RectF n0;
    public byte o0;
    public final g7b p0;
    public final trb q0;
    public int r0;
    public boolean s0;

    public q6b(g7b g7bVar, ContextThemeWrapper contextThemeWrapper, trb trbVar, tl0 tl0Var) {
        super(trbVar, contextThemeWrapper, false);
        this.n0 = new RectF();
        this.r0 = 8;
        this.q0 = trbVar;
        this.p0 = g7bVar;
        this.m0 = new xl0(tl0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(hl.o());
        removeView(this.r);
        setForeground(xrb.Y(xrb.p1(0.08f, -1), 8, 8));
        setPadding(hl.M(24.0f), 0, hl.M(24.0f), 0);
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
        d7b[] d7bVarArr;
        g7b g7bVar = this.p0;
        super.setAlpha((!g7bVar.E || (d7bVarArr = g7bVar.I) == null || d7bVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.o0 = (byte) 2;
        i(xd6.M0(2131752562, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.o0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gn2 gn2Var = new gn2(2131231755, 0);
        gn2Var.c(hl.M(22.0f));
        gn2Var.r = hl.M(1.0f);
        gn2Var.s = hl.M(2.0f);
        gn2Var.H = 1.2f;
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.M0(2131745400, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.o0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gn2 gn2Var = new gn2(2131231734, 0);
        gn2Var.c(hl.M(20.0f));
        gn2Var.r = hl.M(-3.0f);
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.M0(2131745398, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.o0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gn2 gn2Var = new gn2(2131231765, 0);
        gn2Var.c(hl.M(20.0f));
        gn2Var.r = hl.M(-3.0f);
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.M0(2131745397, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.r0 = i;
        setForeground(xrb.Y(xrb.v0(xrb.i6, this.q0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.o0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gn2 gn2Var = new gn2(2131231735, 0);
        gn2Var.c(hl.M(20.0f));
        gn2Var.r = hl.M(-3.0f);
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.M0(2131745396, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.o0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.o0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gn2 gn2Var = new gn2(2131232550, 0);
        gn2Var.c(hl.M(20.0f));
        gn2Var.r = hl.M(-3.0f);
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.M0(2131745394, null));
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
