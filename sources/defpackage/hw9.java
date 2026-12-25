package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class hw9 extends lv9 implements w6c, e5c {
    public final z6c n;
    public final Paint r;
    public final Paint s;
    public zx9 w;
    public boolean x;

    public hw9(Context context, z6c z6cVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = z6cVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.el));
        hashSet.add(Integer.valueOf(d7c.fg));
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
        arrayList.add(elf.a((i + h) - cn.M(12.0f), 0, cn.M(12.0f) + (h() - h), cn.M(12.0f)));
    }

    public mn0 getRow() {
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
        f5c textSelectionHelper;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int h = (h() - i) / 4;
        int i2 = i + h;
        int h2 = h() - h;
        zx9 zx9Var = this.w;
        if (zx9Var != null && (textSelectionHelper = zx9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U >= textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - cn.M(12.0f), 0.0f, cn.M(12.0f) + h2, cn.M(12.0f), cn.M(6.0f), cn.M(6.0f), this.s);
                float M = (cn.M(12.0f) - cn.M(1.0f)) / 2.0f;
                RectF rectF = cn.P;
                rectF.set(i2, M, h2, cn.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, cn.M(0.5f), cn.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (cn.M(12.0f) - cn.M(1.0f)) / 2.0f;
        RectF rectF2 = cn.P;
        rectF2.set(i2, M2, h2, cn.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, cn.M(0.5f), cn.M(0.5f), this.r);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(12.0f));
    }

    @Override
    public final void updateColors() {
        int i = d7c.el;
        z6c z6cVar = this.n;
        this.r.setColor(d7c.u0(i, z6cVar));
        this.s.setColor(d7c.u0(d7c.fg, z6cVar));
    }
}
