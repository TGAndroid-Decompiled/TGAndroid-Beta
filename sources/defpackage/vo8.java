package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class vo8 extends jo8 {
    public final byte r = 1;
    public final qa9 s;

    public vo8(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        trb trbVar;
        boolean o;
        trb trbVar2;
        byte b = this.r;
        qa9 qa9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = hl.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                wo8 wo8Var = (wo8) ((ox0) qa9Var).d;
                wo8Var.k2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, wo8Var.Z1);
                canvas.drawRoundRect(rectF, hl.M(8.0f), hl.M(8.0f), wo8Var.k2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = hl.M(10.0f);
                RectF rectF2 = hl.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) qa9Var).c;
                premiumPreviewFragment.T.reset();
                premiumPreviewFragment.T.postScale(1.0f, premiumPreviewFragment.O / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.T.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.S.setLocalMatrix(premiumPreviewFragment.T);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                trbVar = ((e) premiumPreviewFragment).resourceProvider;
                if (trbVar != null) {
                    trbVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = trbVar2.a();
                } else {
                    o = xrb.I.o();
                }
                if (o) {
                    float M2 = hl.M(1.0f);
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

    public vo8(ox0 ox0Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.s = ox0Var;
    }
}
