package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class lab extends g61 {
    public final an0 m0;
    public final RectF n0;
    public byte o0;
    public final bbb p0;
    public final nvb q0;
    public int r0;
    public boolean s0;

    public lab(bbb bbbVar, ContextThemeWrapper contextThemeWrapper, nvb nvbVar, wm0 wm0Var) {
        super(nvbVar, contextThemeWrapper, false);
        this.n0 = new RectF();
        this.r0 = 8;
        this.q0 = nvbVar;
        this.p0 = bbbVar;
        this.m0 = new an0(wm0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(ul.o());
        removeView(this.r);
        setForeground(svb.Y(svb.r1(0.08f, -1), 8, 8));
        setPadding(ul.M(24.0f), 0, ul.M(24.0f), 0);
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
        yab[] yabVarArr;
        bbb bbbVar = this.p0;
        super.setAlpha((!bbbVar.E || (yabVarArr = bbbVar.I) == null || yabVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.o0 = (byte) 2;
        i(fg6.M0(2131752563, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.o0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        ro2 ro2Var = new ro2(2131231755, 0);
        ro2Var.c(ul.M(22.0f));
        ro2Var.r = ul.M(1.0f);
        ro2Var.s = ul.M(2.0f);
        ro2Var.H = 1.2f;
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fg6.M0(2131745353, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.o0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        ro2 ro2Var = new ro2(2131231734, 0);
        ro2Var.c(ul.M(20.0f));
        ro2Var.r = ul.M(-3.0f);
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fg6.M0(2131745351, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.o0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        ro2 ro2Var = new ro2(2131231765, 0);
        ro2Var.c(ul.M(20.0f));
        ro2Var.r = ul.M(-3.0f);
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fg6.M0(2131745350, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.r0 = i;
        setForeground(svb.Y(svb.w0(svb.i6, this.q0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.o0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        ro2 ro2Var = new ro2(2131231735, 0);
        ro2Var.c(ul.M(20.0f));
        ro2Var.r = ul.M(-3.0f);
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fg6.M0(2131745349, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.o0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.o0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        ro2 ro2Var = new ro2(2131232555, 0);
        ro2Var.c(ul.M(20.0f));
        ro2Var.r = ul.M(-3.0f);
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fg6.M0(2131745347, null));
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
