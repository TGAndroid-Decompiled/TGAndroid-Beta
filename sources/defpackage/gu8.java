package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class gu8 extends vt8 {
    public final byte r = 1;
    public final fg9 s;

    public gu8(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        cyb cybVar;
        boolean o;
        cyb cybVar2;
        byte b = this.r;
        fg9 fg9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = bm.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                hu8 hu8Var = (hu8) ((wy0) fg9Var).d;
                hu8Var.g2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, hu8Var.V1);
                canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), hu8Var.g2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = bm.M(10.0f);
                RectF rectF2 = bm.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) fg9Var).c;
                premiumPreviewFragment.T.reset();
                premiumPreviewFragment.T.postScale(1.0f, premiumPreviewFragment.O / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.T.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.S.setLocalMatrix(premiumPreviewFragment.T);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                cybVar = ((e) premiumPreviewFragment).resourceProvider;
                if (cybVar != null) {
                    cybVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = cybVar2.a();
                } else {
                    o = gyb.I.o();
                }
                if (o) {
                    float M2 = bm.M(1.0f);
                    premiumPreviewFragment.R.setStrokeWidth(M2);
                    canvas.save();
                    canvas.translate(rectF2.left, rectF2.top);
                    rectF2.offset(-rectF2.left, -rectF2.top);
                    float f = M2 / 2.0f;
                    rectF2.inset(f, f);
                    canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.R);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    public gu8(wy0 wy0Var, Context context, cyb cybVar) {
        super(context, cybVar);
        this.s = wy0Var;
    }
}
