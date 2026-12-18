package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class bya extends js4 {
    public final qxa b0;
    public final m0b c0;

    public bya(m0b m0bVar, Context context, f6c f6cVar, qxa qxaVar) {
        super(context, f6cVar);
        this.c0 = m0bVar;
        this.b0 = qxaVar;
    }

    @Override
    public final int getColumnsCount() {
        return this.c0.d1[m0b.l0(this.b0.y) ? 1 : 0];
    }

    @Override
    public final int getViewType() {
        setIsSingleCell(false);
        int i = this.b0.y;
        if (i == 0 || i == 5) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i != 2 && i != 4) {
            if (i == 3) {
                return 5;
            }
            if (i != 7) {
                if (i == 6) {
                    if (this.c0.z0.getTabsCount() == 1) {
                        setIsSingleCell(true);
                        return 1;
                    }
                } else if (m0b.l0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        m0b m0bVar = this.c0;
        Paint paint = m0bVar.K0;
        if (m0bVar.N1 == null) {
            paint.setColor(m0bVar.c0(j6c.X5));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }
}
