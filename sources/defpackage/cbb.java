package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class cbb extends l61 {
    public final gn0 m0;
    public final RectF n0;
    public byte o0;
    public final sbb p0;
    public final ewb q0;
    public int r0;
    public boolean s0;

    public cbb(sbb sbbVar, ContextThemeWrapper contextThemeWrapper, ewb ewbVar, cn0 cn0Var) {
        super(ewbVar, contextThemeWrapper, false);
        this.n0 = new RectF();
        this.r0 = 8;
        this.q0 = ewbVar;
        this.p0 = sbbVar;
        this.m0 = new gn0(cn0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(am.o());
        removeView(this.r);
        setForeground(jwb.Y(jwb.r1(0.08f, -1), 8, 8));
        setPadding(am.M(24.0f), 0, am.M(24.0f), 0);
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
        pbb[] pbbVarArr;
        sbb sbbVar = this.p0;
        super.setAlpha((!sbbVar.E || (pbbVarArr = sbbVar.I) == null || pbbVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.o0 = (byte) 2;
        i(jh6.M0(2131752564, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.o0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        wo2 wo2Var = new wo2(2131231756, 0);
        wo2Var.c(am.M(22.0f));
        wo2Var.r = am.M(1.0f);
        wo2Var.s = am.M(2.0f);
        wo2Var.H = 1.2f;
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) jh6.M0(2131745330, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.o0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        wo2 wo2Var = new wo2(2131231735, 0);
        wo2Var.c(am.M(20.0f));
        wo2Var.r = am.M(-3.0f);
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) jh6.M0(2131745328, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.o0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        wo2 wo2Var = new wo2(2131231766, 0);
        wo2Var.c(am.M(20.0f));
        wo2Var.r = am.M(-3.0f);
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) jh6.M0(2131745327, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.r0 = i;
        setForeground(jwb.Y(jwb.w0(jwb.i6, this.q0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.o0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        wo2 wo2Var = new wo2(2131231736, 0);
        wo2Var.c(am.M(20.0f));
        wo2Var.r = am.M(-3.0f);
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) jh6.M0(2131745326, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.o0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.o0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        wo2 wo2Var = new wo2(2131232557, 0);
        wo2Var.c(am.M(20.0f));
        wo2Var.r = am.M(-3.0f);
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) jh6.M0(2131745324, null));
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
