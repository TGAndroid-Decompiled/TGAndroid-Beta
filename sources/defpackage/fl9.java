package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class fl9 extends kk9 implements ptb, yrb {
    public final stb n;
    public final Paint r;
    public final Paint s;
    public wm9 w;
    public boolean x;

    public fl9(Context context, stb stbVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = stbVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.ml));
        hashSet.add(Integer.valueOf(xtb.lg));
    }

    @Override
    public final void e(int i) {
        invalidate();
    }

    public final int g() {
        int i;
        int measuredWidth = getMeasuredWidth();
        if (this.x) {
            i = this.c;
        } else {
            i = 0;
        }
        return measuredWidth - i;
    }

    public jl0 getRow() {
        return this.a;
    }

    @Override
    public final void k(ArrayList arrayList) {
        int i;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int g = (g() - i) / 4;
        arrayList.add(o4f.a((i + g) - ol.M(12.0f), 0, ol.M(12.0f) + (g() - g), ol.M(12.0f)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Canvas canvas2;
        zrb textSelectionHelper;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int g = (g() - i) / 4;
        int i2 = i + g;
        int g2 = g() - g;
        wm9 wm9Var = this.w;
        if (wm9Var != null && (textSelectionHelper = wm9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S >= textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - ol.M(12.0f), 0.0f, ol.M(12.0f) + g2, ol.M(12.0f), ol.M(6.0f), ol.M(6.0f), this.s);
                float M = (ol.M(12.0f) - ol.M(1.0f)) / 2.0f;
                RectF rectF = ol.P;
                rectF.set(i2, M, g2, ol.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, ol.M(0.5f), ol.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (ol.M(12.0f) - ol.M(1.0f)) / 2.0f;
        RectF rectF2 = ol.P;
        rectF2.set(i2, M2, g2, ol.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, ol.M(0.5f), ol.M(0.5f), this.r);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(12.0f));
    }

    @Override
    public final void updateColors() {
        int i = xtb.ml;
        stb stbVar = this.n;
        this.r.setColor(xtb.v0(i, stbVar));
        this.s.setColor(xtb.v0(xtb.lg, stbVar));
    }
}
