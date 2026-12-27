package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class dmb extends z71 {
    public final to0 p0;
    public final RectF q0;
    public byte r0;
    public final umb s0;
    public final krd t0;
    public int u0;
    public boolean v0;

    public dmb(umb umbVar, ContextThemeWrapper contextThemeWrapper, krd krdVar, po0 po0Var) {
        super(krdVar, contextThemeWrapper, false);
        this.q0 = new RectF();
        this.u0 = 8;
        this.t0 = krdVar;
        this.s0 = umbVar;
        this.p0 = new to0(po0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(an.o());
        removeView(this.r);
        setForeground(ord.W(ord.q1(0.08f, -1), 8, 8));
        setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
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
        rmb[] rmbVarArr;
        umb umbVar = this.s0;
        super.setAlpha((!umbVar.H || (rmbVarArr = umbVar.L) == null || rmbVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.r0 = (byte) 2;
        i(qo6.M0(2131752532, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.r0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        hr2 hr2Var = new hr2(2131231761, 0);
        hr2Var.c(an.M(22.0f));
        hr2Var.r = an.M(1.0f);
        hr2Var.s = an.M(2.0f);
        hr2Var.K = 1.2f;
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.M0(2131745236, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.r0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        hr2 hr2Var = new hr2(2131231740, 0);
        hr2Var.c(an.M(20.0f));
        hr2Var.r = an.M(-3.0f);
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.M0(2131745234, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.r0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        hr2 hr2Var = new hr2(2131231771, 0);
        hr2Var.c(an.M(20.0f));
        hr2Var.r = an.M(-3.0f);
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.M0(2131745233, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.u0 = i;
        setForeground(ord.W(ord.u0(ord.c6, this.t0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.r0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        hr2 hr2Var = new hr2(2131231741, 0);
        hr2Var.c(an.M(20.0f));
        hr2Var.r = an.M(-3.0f);
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.M0(2131745232, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.r0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.r0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        hr2 hr2Var = new hr2(2131232562, 0);
        hr2Var.c(an.M(20.0f));
        hr2Var.r = an.M(-3.0f);
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.M0(2131745230, null));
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
