package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class nkb extends f71 {
    public final xn0 p0;
    public final RectF q0;
    public byte r0;
    public final dlb s0;
    public final f6c t0;
    public int u0;
    public boolean v0;

    public nkb(dlb dlbVar, ContextThemeWrapper contextThemeWrapper, f6c f6cVar, tn0 tn0Var) {
        super(f6cVar, contextThemeWrapper, false);
        this.q0 = new RectF();
        this.u0 = 8;
        this.t0 = f6cVar;
        this.s0 = dlbVar;
        this.p0 = new xn0(tn0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(cm.o());
        removeView(this.r);
        setForeground(j6c.V(j6c.p1(0.08f, -1), 8, 8));
        setPadding(cm.M(24.0f), 0, cm.M(24.0f), 0);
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
        alb[] albVarArr;
        dlb dlbVar = this.s0;
        super.setAlpha((!dlbVar.H || (albVarArr = dlbVar.L) == null || albVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.r0 = (byte) 2;
        i(on6.M0(2131752564, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.r0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        mq2 mq2Var = new mq2(2131231760, 0);
        mq2Var.c(cm.M(22.0f));
        mq2Var.r = cm.M(1.0f);
        mq2Var.s = cm.M(2.0f);
        mq2Var.K = 1.2f;
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) on6.M0(2131745278, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.r0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        mq2 mq2Var = new mq2(2131231739, 0);
        mq2Var.c(cm.M(20.0f));
        mq2Var.r = cm.M(-3.0f);
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) on6.M0(2131745276, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.r0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        mq2 mq2Var = new mq2(2131231770, 0);
        mq2Var.c(cm.M(20.0f));
        mq2Var.r = cm.M(-3.0f);
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) on6.M0(2131745275, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.u0 = i;
        setForeground(j6c.V(j6c.u0(j6c.c6, this.t0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.r0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        mq2 mq2Var = new mq2(2131231740, 0);
        mq2Var.c(cm.M(20.0f));
        mq2Var.r = cm.M(-3.0f);
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) on6.M0(2131745274, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.r0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.r0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        mq2 mq2Var = new mq2(2131232561, 0);
        mq2Var.c(cm.M(20.0f));
        mq2Var.r = cm.M(-3.0f);
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) on6.M0(2131745272, null));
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
