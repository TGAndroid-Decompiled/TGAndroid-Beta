package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class vcb extends o61 {
    public final gn0 m0;
    public final RectF n0;
    public byte o0;
    public final ldb p0;
    public final cyb q0;
    public int r0;
    public boolean s0;

    public vcb(ldb ldbVar, ContextThemeWrapper contextThemeWrapper, cyb cybVar, cn0 cn0Var) {
        super(cybVar, contextThemeWrapper, false);
        this.n0 = new RectF();
        this.r0 = 8;
        this.q0 = cybVar;
        this.p0 = ldbVar;
        this.m0 = new gn0(cn0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(bm.o());
        removeView(this.r);
        setForeground(gyb.V(gyb.p1(0.08f, -1), 8, 8));
        setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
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
        idb[] idbVarArr;
        ldb ldbVar = this.p0;
        super.setAlpha((!ldbVar.E || (idbVarArr = ldbVar.I) == null || idbVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.o0 = (byte) 2;
        i(ki6.M0(2131752564, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.o0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        ip2 ip2Var = new ip2(2131231756, 0);
        ip2Var.c(bm.M(22.0f));
        ip2Var.r = bm.M(1.0f);
        ip2Var.s = bm.M(2.0f);
        ip2Var.H = 1.2f;
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131745314, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.o0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        ip2 ip2Var = new ip2(2131231735, 0);
        ip2Var.c(bm.M(20.0f));
        ip2Var.r = bm.M(-3.0f);
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131745312, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.o0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        ip2 ip2Var = new ip2(2131231766, 0);
        ip2Var.c(bm.M(20.0f));
        ip2Var.r = bm.M(-3.0f);
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131745311, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.r0 = i;
        setForeground(gyb.V(gyb.u0(gyb.c6, this.q0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.o0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        ip2 ip2Var = new ip2(2131231736, 0);
        ip2Var.c(bm.M(20.0f));
        ip2Var.r = bm.M(-3.0f);
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131745310, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.o0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.o0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        ip2 ip2Var = new ip2(2131232557, 0);
        ip2Var.c(bm.M(20.0f));
        ip2Var.r = bm.M(-3.0f);
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131745308, null));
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
