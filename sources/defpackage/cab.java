package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class cab extends b61 {
    public final vm0 m0;
    public final RectF n0;
    public byte o0;
    public final sab p0;
    public final hvb q0;
    public int r0;
    public boolean s0;

    public cab(sab sabVar, ContextThemeWrapper contextThemeWrapper, hvb hvbVar, rm0 rm0Var) {
        super(hvbVar, contextThemeWrapper, false);
        this.n0 = new RectF();
        this.r0 = 8;
        this.q0 = hvbVar;
        this.p0 = sabVar;
        this.m0 = new vm0(rm0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(pl.o());
        removeView(this.r);
        setForeground(lvb.Y(lvb.p1(0.08f, -1), 8, 8));
        setPadding(pl.M(24.0f), 0, pl.M(24.0f), 0);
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
        pab[] pabVarArr;
        sab sabVar = this.p0;
        super.setAlpha((!sabVar.E || (pabVarArr = sabVar.I) == null || pabVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.o0 = (byte) 2;
        i(ag6.M0(2131752562, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.o0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        no2 no2Var = new no2(2131231755, 0);
        no2Var.c(pl.M(22.0f));
        no2Var.r = pl.M(1.0f);
        no2Var.s = pl.M(2.0f);
        no2Var.H = 1.2f;
        spannableStringBuilder.setSpan(no2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ag6.M0(2131745352, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.o0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        no2 no2Var = new no2(2131231734, 0);
        no2Var.c(pl.M(20.0f));
        no2Var.r = pl.M(-3.0f);
        spannableStringBuilder.setSpan(no2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ag6.M0(2131745350, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.o0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        no2 no2Var = new no2(2131231765, 0);
        no2Var.c(pl.M(20.0f));
        no2Var.r = pl.M(-3.0f);
        spannableStringBuilder.setSpan(no2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ag6.M0(2131745349, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.r0 = i;
        setForeground(lvb.Y(lvb.v0(lvb.i6, this.q0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.o0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        no2 no2Var = new no2(2131231735, 0);
        no2Var.c(pl.M(20.0f));
        no2Var.r = pl.M(-3.0f);
        spannableStringBuilder.setSpan(no2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ag6.M0(2131745348, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.o0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.o0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        no2 no2Var = new no2(2131232555, 0);
        no2Var.c(pl.M(20.0f));
        no2Var.r = pl.M(-3.0f);
        spannableStringBuilder.setSpan(no2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ag6.M0(2131745346, null));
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
