package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class tla extends sm4 {
    public final gla V;
    public final eoa W;

    public tla(eoa eoaVar, Context context, gla glaVar) {
        super(context, null);
        this.W = eoaVar;
        this.V = glaVar;
    }

    @Override
    public final int getColumnsCount() {
        return this.W.p1[eoa.j0(this.V.F) ? 1 : 0];
    }

    @Override
    public final int getViewType() {
        setIsSingleCell(false);
        int i = this.V.F;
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
                    if (this.W.L0.getTabsCount() == 1) {
                        setIsSingleCell(true);
                        return 1;
                    }
                } else if (eoa.j0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        eoa eoaVar = this.W;
        Paint paint = eoaVar.W0;
        paint.setColor(eoaVar.c0(ctb.d6));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
