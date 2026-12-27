package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class ax9 extends fw9 implements hrd, ppd {
    public final krd n;
    public final Paint r;
    public final Paint s;
    public ty9 w;
    public boolean x;

    public ax9(Context context, krd krdVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = krdVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.el));
        hashSet.add(Integer.valueOf(ord.fg));
    }

    @Override
    public final void e(int i) {
        invalidate();
    }

    @Override
    public final void g(ArrayList arrayList) {
        int i;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int h = (h() - i) / 4;
        arrayList.add(t5h.a((i + h) - an.M(12.0f), 0, an.M(12.0f) + (h() - h), an.M(12.0f)));
    }

    public jn0 getRow() {
        return this.a;
    }

    public final int h() {
        int i;
        int measuredWidth = getMeasuredWidth();
        if (this.x) {
            i = this.c;
        } else {
            i = 0;
        }
        return measuredWidth - i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Canvas canvas2;
        qpd textSelectionHelper;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int h = (h() - i) / 4;
        int i2 = i + h;
        int h2 = h() - h;
        ty9 ty9Var = this.w;
        if (ty9Var != null && (textSelectionHelper = ty9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U >= textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - an.M(12.0f), 0.0f, an.M(12.0f) + h2, an.M(12.0f), an.M(6.0f), an.M(6.0f), this.s);
                float M = (an.M(12.0f) - an.M(1.0f)) / 2.0f;
                RectF rectF = an.P;
                rectF.set(i2, M, h2, an.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, an.M(0.5f), an.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (an.M(12.0f) - an.M(1.0f)) / 2.0f;
        RectF rectF2 = an.P;
        rectF2.set(i2, M2, h2, an.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, an.M(0.5f), an.M(0.5f), this.r);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(12.0f));
    }

    @Override
    public final void updateColors() {
        int i = ord.el;
        krd krdVar = this.n;
        this.r.setColor(ord.u0(i, krdVar));
        this.s.setColor(ord.u0(ord.fg, krdVar));
    }
}
