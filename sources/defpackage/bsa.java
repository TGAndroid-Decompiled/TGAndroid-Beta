package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class bsa extends po4 {
    public final qra V;
    public final kua W;

    public bsa(kua kuaVar, Context context, k0c k0cVar, qra qraVar) {
        super(context, k0cVar);
        this.W = kuaVar;
        this.V = qraVar;
    }

    @Override
    public final int getColumnsCount() {
        return this.W.c1[kua.m0(this.V.y) ? 1 : 0];
    }

    @Override
    public final int getViewType() {
        setIsSingleCell(false);
        int i = this.V.y;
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
                    if (this.W.w0.getTabsCount() == 1) {
                        setIsSingleCell(true);
                        return 1;
                    }
                } else if (kua.m0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        kua kuaVar = this.W;
        Paint paint = kuaVar.H0;
        paint.setColor(kuaVar.d0(p0c.X5));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
