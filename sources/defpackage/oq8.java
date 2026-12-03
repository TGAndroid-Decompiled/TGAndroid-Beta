package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class oq8 extends dq8 {
    public final byte r = 0;
    public final kc9 s;

    public oq8(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        rtb rtbVar;
        boolean o;
        rtb rtbVar2;
        byte b = this.r;
        kc9 kc9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = ol.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                pq8 pq8Var = (pq8) ((ly0) kc9Var).d;
                pq8Var.g2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, pq8Var.V1);
                canvas.drawRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), pq8Var.g2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = ol.M(10.0f);
                RectF rectF2 = ol.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) kc9Var).c;
                premiumPreviewFragment.T.reset();
                premiumPreviewFragment.T.postScale(1.0f, premiumPreviewFragment.O / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.T.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.S.setLocalMatrix(premiumPreviewFragment.T);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                rtbVar = ((e) premiumPreviewFragment).resourceProvider;
                if (rtbVar != null) {
                    rtbVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = rtbVar2.b();
                } else {
                    o = wtb.I.o();
                }
                if (o) {
                    float M2 = ol.M(1.0f);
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

    public oq8(ly0 ly0Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.s = ly0Var;
    }
}
