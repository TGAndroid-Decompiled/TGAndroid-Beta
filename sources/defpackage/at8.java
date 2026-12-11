package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class at8 extends ps8 {
    public final byte r = 1;
    public final xe9 s;

    public at8(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ewb ewbVar;
        boolean o;
        ewb ewbVar2;
        byte b = this.r;
        xe9 xe9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = am.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                bt8 bt8Var = (bt8) ((wy0) xe9Var).d;
                bt8Var.g2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, bt8Var.V1);
                canvas.drawRoundRect(rectF, am.M(8.0f), am.M(8.0f), bt8Var.g2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = am.M(10.0f);
                RectF rectF2 = am.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) xe9Var).c;
                premiumPreviewFragment.T.reset();
                premiumPreviewFragment.T.postScale(1.0f, premiumPreviewFragment.O / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.T.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.S.setLocalMatrix(premiumPreviewFragment.T);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                ewbVar = ((e) premiumPreviewFragment).resourceProvider;
                if (ewbVar != null) {
                    ewbVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = ewbVar2.b();
                } else {
                    o = jwb.I.o();
                }
                if (o) {
                    float M2 = am.M(1.0f);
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

    public at8(wy0 wy0Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.s = wy0Var;
    }
}
