package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class ni9 extends rh9 implements tqb, bpb {
    public final wqb n;
    public final Paint r;
    public final Paint s;
    public fk9 w;
    public boolean x;

    public ni9(Context context, wqb wqbVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = wqbVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.ml));
        hashSet.add(Integer.valueOf(brb.lg));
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

    public ml0 getRow() {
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
        arrayList.add(c1f.a((i + g) - hm.L(12.0f), 0, hm.L(12.0f) + (g() - g), hm.L(12.0f)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Canvas canvas2;
        cpb textSelectionHelper;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int g = (g() - i) / 4;
        int i2 = i + g;
        int g2 = g() - g;
        fk9 fk9Var = this.w;
        if (fk9Var != null && (textSelectionHelper = fk9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S >= textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - hm.L(12.0f), 0.0f, hm.L(12.0f) + g2, hm.L(12.0f), hm.L(6.0f), hm.L(6.0f), this.s);
                float L = (hm.L(12.0f) - hm.L(1.0f)) / 2.0f;
                RectF rectF = hm.P;
                rectF.set(i2, L, g2, hm.L(1.0f) + L);
                canvas2.drawRoundRect(rectF, hm.L(0.5f), hm.L(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float L2 = (hm.L(12.0f) - hm.L(1.0f)) / 2.0f;
        RectF rectF2 = hm.P;
        rectF2.set(i2, L2, g2, hm.L(1.0f) + L2);
        canvas2.drawRoundRect(rectF2, hm.L(0.5f), hm.L(0.5f), this.r);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(12.0f));
    }

    @Override
    public final void updateColors() {
        int i = brb.ml;
        wqb wqbVar = this.n;
        this.r.setColor(brb.v0(i, wqbVar));
        this.s.setColor(brb.v0(brb.lg, wqbVar));
    }
}
