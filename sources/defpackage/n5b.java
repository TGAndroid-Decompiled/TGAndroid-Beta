package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class n5b extends k61 {
    public final rn0 p0;
    public final RectF q0;
    public byte r0;
    public final e6b s0;
    public final wue t0;
    public int u0;
    public boolean v0;

    public n5b(e6b e6bVar, ContextThemeWrapper contextThemeWrapper, wue wueVar, nn0 nn0Var) {
        super(wueVar, contextThemeWrapper, false);
        this.q0 = new RectF();
        this.u0 = 8;
        this.t0 = wueVar;
        this.s0 = e6bVar;
        this.p0 = new rn0(nn0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(pm.o());
        removeView(this.r);
        setForeground(ave.W(ave.q1(0.08f, -1), 8, 8));
        setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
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
        b6b[] b6bVarArr;
        e6b e6bVar = this.s0;
        super.setAlpha((!e6bVar.H || (b6bVarArr = e6bVar.L) == null || b6bVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.r0 = (byte) 2;
        i(rf6.M0(2131752532, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.r0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        fn2 fn2Var = new fn2(2131231761, 0);
        fn2Var.c(pm.M(22.0f));
        fn2Var.r = pm.M(1.0f);
        fn2Var.s = pm.M(2.0f);
        fn2Var.K = 1.2f;
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.M0(2131745203, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.r0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        fn2 fn2Var = new fn2(2131231740, 0);
        fn2Var.c(pm.M(20.0f));
        fn2Var.r = pm.M(-3.0f);
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.M0(2131745201, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.r0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        fn2 fn2Var = new fn2(2131231771, 0);
        fn2Var.c(pm.M(20.0f));
        fn2Var.r = pm.M(-3.0f);
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.M0(2131745200, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.u0 = i;
        setForeground(ave.W(ave.u0(ave.c6, this.t0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.r0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        fn2 fn2Var = new fn2(2131231741, 0);
        fn2Var.c(pm.M(20.0f));
        fn2Var.r = pm.M(-3.0f);
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.M0(2131745199, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.r0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.r0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        fn2 fn2Var = new fn2(2131232562, 0);
        fn2Var.c(pm.M(20.0f));
        fn2Var.r = pm.M(-3.0f);
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.M0(2131745197, null));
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
