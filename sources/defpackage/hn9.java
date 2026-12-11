package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class hn9 extends mm9 implements bwb, kub {
    public final ewb n;
    public final Paint r;
    public final Paint s;
    public zo9 w;
    public boolean x;

    public hn9(Context context, ewb ewbVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = ewbVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.kl));
        hashSet.add(Integer.valueOf(jwb.lg));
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

    public wl0 getRow() {
        return this.a;
    }

    @Override
    public final void j(ArrayList arrayList) {
        int i;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int g = (g() - i) / 4;
        arrayList.add(z6f.a((i + g) - am.M(12.0f), 0, am.M(12.0f) + (g() - g), am.M(12.0f)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Canvas canvas2;
        lub textSelectionHelper;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int g = (g() - i) / 4;
        int i2 = i + g;
        int g2 = g() - g;
        zo9 zo9Var = this.w;
        if (zo9Var != null && (textSelectionHelper = zo9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S >= textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - am.M(12.0f), 0.0f, am.M(12.0f) + g2, am.M(12.0f), am.M(6.0f), am.M(6.0f), this.s);
                float M = (am.M(12.0f) - am.M(1.0f)) / 2.0f;
                RectF rectF = am.P;
                rectF.set(i2, M, g2, am.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, am.M(0.5f), am.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (am.M(12.0f) - am.M(1.0f)) / 2.0f;
        RectF rectF2 = am.P;
        rectF2.set(i2, M2, g2, am.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, am.M(0.5f), am.M(0.5f), this.r);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(12.0f));
    }

    @Override
    public final void updateColors() {
        int i = jwb.kl;
        ewb ewbVar = this.n;
        this.r.setColor(jwb.w0(i, ewbVar));
        this.s.setColor(jwb.w0(jwb.lg, ewbVar));
    }
}
