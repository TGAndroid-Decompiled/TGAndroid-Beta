package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.y;
public final class ov8 extends ev8 {
    public final byte r = 1;
    public final bh9 s;

    public ov8(y yVar, Context context) {
        super(context, null);
        this.s = yVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ule uleVar;
        boolean o;
        ule uleVar2;
        byte b = this.r;
        bh9 bh9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = nm.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                pv8 pv8Var = (pv8) ((vc) bh9Var).d;
                pv8Var.j2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, pv8Var.Y1);
                canvas.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), pv8Var.j2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = nm.M(10.0f);
                RectF rectF2 = nm.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((y) bh9Var).c;
                premiumPreviewFragment.W.reset();
                premiumPreviewFragment.W.postScale(1.0f, premiumPreviewFragment.R / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.W.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.V.setLocalMatrix(premiumPreviewFragment.W);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.X);
                uleVar = ((e) premiumPreviewFragment).resourceProvider;
                if (uleVar != null) {
                    uleVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = uleVar2.a();
                } else {
                    o = yle.I.o();
                }
                if (o) {
                    float M2 = nm.M(1.0f);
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

    public ov8(vc vcVar, Context context, ule uleVar) {
        super(context, uleVar);
        this.s = vcVar;
    }
}
