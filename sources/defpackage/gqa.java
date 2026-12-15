package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class gqa extends ro4 {
    public final tpa V;
    public final tsa W;

    public gqa(tsa tsaVar, Context context, cyb cybVar, tpa tpaVar) {
        super(context, cybVar);
        this.W = tsaVar;
        this.V = tpaVar;
    }

    @Override
    public final int getColumnsCount() {
        return this.W.p1[tsa.m0(this.V.F) ? 1 : 0];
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
                } else if (tsa.m0(i)) {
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
        tsa tsaVar = this.W;
        Paint paint = tsaVar.W0;
        if (tsaVar.e2 == null) {
            paint.setColor(tsaVar.e0(gyb.X5));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }
}
