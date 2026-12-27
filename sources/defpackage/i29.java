package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class i29 extends x19 {
    public final byte r = 1;
    public final no9 s;

    public i29(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        krd krdVar;
        boolean o;
        krd krdVar2;
        byte b = this.r;
        no9 no9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = an.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                j29 j29Var = (j29) ((zc) no9Var).d;
                j29Var.j2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, j29Var.Y1);
                canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), j29Var.j2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = an.M(10.0f);
                RectF rectF2 = an.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) no9Var).c;
                premiumPreviewFragment.W.reset();
                premiumPreviewFragment.W.postScale(1.0f, premiumPreviewFragment.R / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.W.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.V.setLocalMatrix(premiumPreviewFragment.W);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.X);
                krdVar = ((e) premiumPreviewFragment).resourceProvider;
                if (krdVar != null) {
                    krdVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = krdVar2.a();
                } else {
                    o = ord.I.o();
                }
                if (o) {
                    float M2 = an.M(1.0f);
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

    public i29(zc zcVar, Context context, krd krdVar) {
        super(context, krdVar);
        this.s = zcVar;
    }
}
