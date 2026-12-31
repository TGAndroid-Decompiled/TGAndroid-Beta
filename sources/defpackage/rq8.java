package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.y;
public final class rq8 extends hq8 {
    public final byte r = 1;
    public final qb9 s;

    public rq8(y yVar, Context context) {
        super(context, null);
        this.s = yVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wue wueVar;
        boolean o;
        wue wueVar2;
        byte b = this.r;
        qb9 qb9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = pm.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                sq8 sq8Var = (sq8) ((xc) qb9Var).d;
                sq8Var.j2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, sq8Var.Y1);
                canvas.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), sq8Var.j2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = pm.M(10.0f);
                RectF rectF2 = pm.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((y) qb9Var).c;
                premiumPreviewFragment.W.reset();
                premiumPreviewFragment.W.postScale(1.0f, premiumPreviewFragment.R / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.W.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.V.setLocalMatrix(premiumPreviewFragment.W);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.X);
                wueVar = ((e) premiumPreviewFragment).resourceProvider;
                if (wueVar != null) {
                    wueVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = wueVar2.a();
                } else {
                    o = ave.I.o();
                }
                if (o) {
                    float M2 = pm.M(1.0f);
                    premiumPreviewFragment.U.setStrokeWidth(M2);
                    canvas.save();
                    canvas.translate(rectF2.left, rectF2.top);
                    rectF2.offset(-rectF2.left, -rectF2.top);
                    float f = M2 / 2.0f;
                    rectF2.inset(f, f);
                    canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    public rq8(xc xcVar, Context context, wue wueVar) {
        super(context, wueVar);
        this.s = xcVar;
    }
}
