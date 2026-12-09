package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class gbb extends l61 {
    public final fn0 m0;
    public final RectF n0;
    public byte o0;
    public final wbb p0;
    public final iwb q0;
    public int r0;
    public boolean s0;

    public gbb(wbb wbbVar, ContextThemeWrapper contextThemeWrapper, iwb iwbVar, bn0 bn0Var) {
        super(iwbVar, contextThemeWrapper, false);
        this.n0 = new RectF();
        this.r0 = 8;
        this.q0 = iwbVar;
        this.p0 = wbbVar;
        this.m0 = new fn0(bn0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(bm.o());
        removeView(this.r);
        setForeground(nwb.Y(nwb.r1(0.08f, -1), 8, 8));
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
        tbb[] tbbVarArr;
        wbb wbbVar = this.p0;
        super.setAlpha((!wbbVar.E || (tbbVarArr = wbbVar.I) == null || tbbVarArr.length <= 0) ? 0.0f : 0.0f);
    }

    public void setCancelState(boolean z) {
        this.o0 = (byte) 2;
        i(kh6.M0(2131752563, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.o0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        wo2 wo2Var = new wo2(2131231756, 0);
        wo2Var.c(bm.M(22.0f));
        wo2Var.r = bm.M(1.0f);
        wo2Var.s = bm.M(2.0f);
        wo2Var.H = 1.2f;
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) kh6.M0(2131745344, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.o0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        wo2 wo2Var = new wo2(2131231735, 0);
        wo2Var.c(bm.M(20.0f));
        wo2Var.r = bm.M(-3.0f);
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) kh6.M0(2131745342, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.o0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        wo2 wo2Var = new wo2(2131231766, 0);
        wo2Var.c(bm.M(20.0f));
        wo2Var.r = bm.M(-3.0f);
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) kh6.M0(2131745341, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.r0 = i;
        setForeground(nwb.Y(nwb.w0(nwb.i6, this.q0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.o0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        wo2 wo2Var = new wo2(2131231736, 0);
        wo2Var.c(bm.M(20.0f));
        wo2Var.r = bm.M(-3.0f);
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) kh6.M0(2131745340, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.o0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.o0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        wo2 wo2Var = new wo2(2131232557, 0);
        wo2Var.c(bm.M(20.0f));
        wo2Var.r = bm.M(-3.0f);
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) kh6.M0(2131745338, null));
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
