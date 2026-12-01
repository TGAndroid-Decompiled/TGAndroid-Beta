package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class ok9 extends tj9 implements vsb, drb {
    public final ysb n;
    public final Paint r;
    public final Paint s;
    public fm9 w;
    public boolean x;

    public ok9(Context context, ysb ysbVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = ysbVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.ml));
        hashSet.add(Integer.valueOf(ctb.lg));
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

    public xk0 getRow() {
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
        arrayList.add(p3f.a((i + g) - gl.M(12.0f), 0, gl.M(12.0f) + (g() - g), gl.M(12.0f)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Canvas canvas2;
        erb textSelectionHelper;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int g = (g() - i) / 4;
        int i2 = i + g;
        int g2 = g() - g;
        fm9 fm9Var = this.w;
        if (fm9Var != null && (textSelectionHelper = fm9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S >= textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - gl.M(12.0f), 0.0f, gl.M(12.0f) + g2, gl.M(12.0f), gl.M(6.0f), gl.M(6.0f), this.s);
                float M = (gl.M(12.0f) - gl.M(1.0f)) / 2.0f;
                RectF rectF = gl.P;
                rectF.set(i2, M, g2, gl.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, gl.M(0.5f), gl.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (gl.M(12.0f) - gl.M(1.0f)) / 2.0f;
        RectF rectF2 = gl.P;
        rectF2.set(i2, M2, g2, gl.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, gl.M(0.5f), gl.M(0.5f), this.r);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(12.0f));
    }

    @Override
    public final void updateColors() {
        int i = ctb.ml;
        ysb ysbVar = this.n;
        this.r.setColor(ctb.v0(i, ysbVar));
        this.s.setColor(ctb.v0(ctb.lg, ysbVar));
    }
}
