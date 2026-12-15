package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class aqa extends oo4 {
    public final npa V;
    public final nsa W;

    public aqa(nsa nsaVar, Context context, rxb rxbVar, npa npaVar) {
        super(context, rxbVar);
        this.W = nsaVar;
        this.V = npaVar;
    }

    @Override
    public final int getColumnsCount() {
        return this.W.p1[nsa.m0(this.V.F) ? 1 : 0];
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
                } else if (nsa.m0(i)) {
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
        nsa nsaVar = this.W;
        Paint paint = nsaVar.W0;
        if (nsaVar.e2 == null) {
            paint.setColor(nsaVar.e0(vxb.X5));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }
}
