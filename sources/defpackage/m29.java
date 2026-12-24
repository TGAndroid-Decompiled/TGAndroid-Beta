package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class m29 extends a29 {
    public final byte r = 0;
    public final to9 s;

    public m29(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        h8c h8cVar;
        boolean o;
        h8c h8cVar2;
        byte b = this.r;
        to9 to9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = cn.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                n29 n29Var = (n29) ((j01) to9Var).d;
                n29Var.j2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, n29Var.Y1);
                canvas.drawRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), n29Var.j2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = cn.M(10.0f);
                RectF rectF2 = cn.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) to9Var).c;
                premiumPreviewFragment.W.reset();
                premiumPreviewFragment.W.postScale(1.0f, premiumPreviewFragment.R / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.W.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.V.setLocalMatrix(premiumPreviewFragment.W);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.X);
                h8cVar = ((e) premiumPreviewFragment).resourceProvider;
                if (h8cVar != null) {
                    h8cVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = h8cVar2.a();
                } else {
                    o = l8c.I.o();
                }
                if (o) {
                    float M2 = cn.M(1.0f);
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

    public m29(j01 j01Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.s = j01Var;
    }
}
