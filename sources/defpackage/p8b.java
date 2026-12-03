package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class p8b extends b61 {
    public final vm0 m0;
    public final RectF n0;
    public byte o0;
    public final f9b p0;
    public final stb q0;
    public int r0;
    public boolean s0;

    public p8b(f9b f9bVar, ContextThemeWrapper contextThemeWrapper, stb stbVar, rm0 rm0Var) {
        super(stbVar, contextThemeWrapper, false);
        this.n0 = new RectF();
        this.r0 = 8;
        this.q0 = stbVar;
        this.p0 = f9bVar;
        this.m0 = new vm0(rm0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(pl.o());
        removeView(this.r);
        setForeground(wtb.Y(wtb.p1(0.08f, -1), 8, 8));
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
        c9b[] c9bVarArr;
        f9b f9bVar = this.p0;
        super.setAlpha((!f9bVar.E || (c9bVarArr = f9bVar.I) == null || c9bVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.o0 = (byte) 2;
        i(qf6.M0(2131752562, null), z, true);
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qf6.M0(2131745392, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.o0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        no2 no2Var = new no2(2131231734, 0);
        no2Var.c(pl.M(20.0f));
        no2Var.r = pl.M(-3.0f);
        spannableStringBuilder.setSpan(no2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qf6.M0(2131745390, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.o0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        no2 no2Var = new no2(2131231765, 0);
        no2Var.c(pl.M(20.0f));
        no2Var.r = pl.M(-3.0f);
        spannableStringBuilder.setSpan(no2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qf6.M0(2131745389, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.r0 = i;
        setForeground(wtb.Y(wtb.v0(wtb.i6, this.q0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.o0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        no2 no2Var = new no2(2131231735, 0);
        no2Var.c(pl.M(20.0f));
        no2Var.r = pl.M(-3.0f);
        spannableStringBuilder.setSpan(no2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qf6.M0(2131745388, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.o0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.o0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        no2 no2Var = new no2(2131232551, 0);
        no2Var.c(pl.M(20.0f));
        no2Var.r = pl.M(-3.0f);
        spannableStringBuilder.setSpan(no2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qf6.M0(2131745386, null));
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
