package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class llb extends d81 {
    public final wo0 p0;
    public final RectF q0;
    public byte r0;
    public final cmb s0;
    public final z6c t0;
    public int u0;
    public boolean v0;

    public llb(cmb cmbVar, ContextThemeWrapper contextThemeWrapper, z6c z6cVar, so0 so0Var) {
        super(z6cVar, contextThemeWrapper, false);
        this.q0 = new RectF();
        this.u0 = 8;
        this.t0 = z6cVar;
        this.s0 = cmbVar;
        this.p0 = new wo0(so0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(cn.o());
        removeView(this.r);
        setForeground(d7c.W(d7c.q1(0.08f, -1), 8, 8));
        setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
    }

    @Override
    public void onDraw(Canvas canvas) {
        boolean z = this.l0;
        RectF rectF = this.q0;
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
        if (this.v0) {
            i = View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + ((int) this.d.c()), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public void setAlpha(float f) {
        zlb[] zlbVarArr;
        cmb cmbVar = this.s0;
        super.setAlpha((!cmbVar.H || (zlbVarArr = cmbVar.L) == null || zlbVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.r0 = (byte) 2;
        i(uo6.M0(2131752532, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.r0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        nr2 nr2Var = new nr2(2131231761, 0);
        nr2Var.c(cn.M(22.0f));
        nr2Var.r = cn.M(1.0f);
        nr2Var.s = cn.M(2.0f);
        nr2Var.K = 1.2f;
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.M0(2131745236, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.r0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        nr2 nr2Var = new nr2(2131231740, 0);
        nr2Var.c(cn.M(20.0f));
        nr2Var.r = cn.M(-3.0f);
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.M0(2131745234, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.r0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        nr2 nr2Var = new nr2(2131231771, 0);
        nr2Var.c(cn.M(20.0f));
        nr2Var.r = cn.M(-3.0f);
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.M0(2131745233, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.u0 = i;
        setForeground(d7c.W(d7c.u0(d7c.c6, this.t0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.r0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        nr2 nr2Var = new nr2(2131231741, 0);
        nr2Var.c(cn.M(20.0f));
        nr2Var.r = cn.M(-3.0f);
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.M0(2131745232, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.r0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.r0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        nr2 nr2Var = new nr2(2131232562, 0);
        nr2Var.c(cn.M(20.0f));
        nr2Var.r = cn.M(-3.0f);
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.M0(2131745230, null));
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
