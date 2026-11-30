package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class lj9 extends qi9 implements qrb, xpb {
    public final trb n;
    public final Paint r;
    public final Paint s;
    public cl9 w;
    public boolean x;

    public lj9(Context context, trb trbVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = trbVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.ml));
        hashSet.add(Integer.valueOf(xrb.lg));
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

    public mk0 getRow() {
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
        arrayList.add(k2f.a((i + g) - hl.M(12.0f), 0, hl.M(12.0f) + (g() - g), hl.M(12.0f)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Canvas canvas2;
        ypb textSelectionHelper;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int g = (g() - i) / 4;
        int i2 = i + g;
        int g2 = g() - g;
        cl9 cl9Var = this.w;
        if (cl9Var != null && (textSelectionHelper = cl9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S >= textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - hl.M(12.0f), 0.0f, hl.M(12.0f) + g2, hl.M(12.0f), hl.M(6.0f), hl.M(6.0f), this.s);
                float M = (hl.M(12.0f) - hl.M(1.0f)) / 2.0f;
                RectF rectF = hl.P;
                rectF.set(i2, M, g2, hl.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, hl.M(0.5f), hl.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (hl.M(12.0f) - hl.M(1.0f)) / 2.0f;
        RectF rectF2 = hl.P;
        rectF2.set(i2, M2, g2, hl.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, hl.M(0.5f), hl.M(0.5f), this.r);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(12.0f));
    }

    @Override
    public final void updateColors() {
        int i = xrb.ml;
        trb trbVar = this.n;
        this.r.setColor(xrb.v0(i, trbVar));
        this.s.setColor(xrb.v0(xrb.lg, trbVar));
    }
}
