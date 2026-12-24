package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class peb extends l61 {
    public final en0 m0;
    public final RectF n0;
    public byte o0;
    public final gfb p0;
    public final k0c q0;
    public int r0;
    public boolean s0;

    public peb(gfb gfbVar, ContextThemeWrapper contextThemeWrapper, k0c k0cVar, an0 an0Var) {
        super(k0cVar, contextThemeWrapper, false);
        this.n0 = new RectF();
        this.r0 = 8;
        this.q0 = k0cVar;
        this.p0 = gfbVar;
        this.m0 = new en0(an0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(bm.o());
        removeView(this.r);
        setForeground(p0c.W(p0c.p1(0.08f, -1), 8, 8));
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
        dfb[] dfbVarArr;
        gfb gfbVar = this.p0;
        super.setAlpha((!gfbVar.E || (dfbVarArr = gfbVar.I) == null || dfbVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.o0 = (byte) 2;
        i(wi6.M0(2131752564, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.o0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gp2 gp2Var = new gp2(2131231760, 0);
        gp2Var.c(bm.M(22.0f));
        gp2Var.r = bm.M(1.0f);
        gp2Var.s = bm.M(2.0f);
        gp2Var.H = 1.2f;
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) wi6.M0(2131745264, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.o0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gp2 gp2Var = new gp2(2131231739, 0);
        gp2Var.c(bm.M(20.0f));
        gp2Var.r = bm.M(-3.0f);
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) wi6.M0(2131745262, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.o0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gp2 gp2Var = new gp2(2131231770, 0);
        gp2Var.c(bm.M(20.0f));
        gp2Var.r = bm.M(-3.0f);
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) wi6.M0(2131745261, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.r0 = i;
        setForeground(p0c.W(p0c.u0(p0c.c6, this.q0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.o0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gp2 gp2Var = new gp2(2131231740, 0);
        gp2Var.c(bm.M(20.0f));
        gp2Var.r = bm.M(-3.0f);
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) wi6.M0(2131745260, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.o0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.o0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gp2 gp2Var = new gp2(2131232561, 0);
        gp2Var.c(bm.M(20.0f));
        gp2Var.r = bm.M(-3.0f);
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) wi6.M0(2131745258, null));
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
