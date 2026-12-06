package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class fs8 extends ur8 {
    public final byte r = 1;
    public final be9 s;

    public fs8(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        nvb nvbVar;
        boolean o;
        nvb nvbVar2;
        byte b = this.r;
        be9 be9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = ul.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                gs8 gs8Var = (gs8) ((ry0) be9Var).d;
                gs8Var.g2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, gs8Var.V1);
                canvas.drawRoundRect(rectF, ul.M(8.0f), ul.M(8.0f), gs8Var.g2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = ul.M(10.0f);
                RectF rectF2 = ul.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) be9Var).c;
                premiumPreviewFragment.T.reset();
                premiumPreviewFragment.T.postScale(1.0f, premiumPreviewFragment.O / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.T.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.S.setLocalMatrix(premiumPreviewFragment.T);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                nvbVar = ((e) premiumPreviewFragment).resourceProvider;
                if (nvbVar != null) {
                    nvbVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = nvbVar2.b();
                } else {
                    o = svb.I.o();
                }
                if (o) {
                    float M2 = ul.M(1.0f);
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

    public fs8(ry0 ry0Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.s = ry0Var;
    }
}
