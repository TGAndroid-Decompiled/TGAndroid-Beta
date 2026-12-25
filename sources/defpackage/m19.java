package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class m19 extends b19 {
    public final byte r = 0;
    public final tn9 s;

    public m19(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        z6c z6cVar;
        boolean o;
        z6c z6cVar2;
        byte b = this.r;
        tn9 tn9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = cn.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                n19 n19Var = (n19) ((i01) tn9Var).d;
                n19Var.j2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, n19Var.Y1);
                canvas.drawRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), n19Var.j2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = cn.M(10.0f);
                RectF rectF2 = cn.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) tn9Var).c;
                premiumPreviewFragment.W.reset();
                premiumPreviewFragment.W.postScale(1.0f, premiumPreviewFragment.R / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.W.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.V.setLocalMatrix(premiumPreviewFragment.W);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.X);
                z6cVar = ((e) premiumPreviewFragment).resourceProvider;
                if (z6cVar != null) {
                    z6cVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = z6cVar2.a();
                } else {
                    o = d7c.I.o();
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

    public m19(i01 i01Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.s = i01Var;
    }
}
