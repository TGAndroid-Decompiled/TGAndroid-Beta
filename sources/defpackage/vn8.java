package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class vn8 extends kn8 {
    public final byte r = 0;
    public final t99 s;

    public vn8(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wqb wqbVar;
        boolean o;
        wqb wqbVar2;
        byte b = this.r;
        t99 t99Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = hm.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                wn8 wn8Var = (wn8) ((ny0) t99Var).d;
                wn8Var.k2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, wn8Var.Z1);
                canvas.drawRoundRect(rectF, hm.L(8.0f), hm.L(8.0f), wn8Var.k2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float L = hm.L(10.0f);
                RectF rectF2 = hm.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) t99Var).c;
                premiumPreviewFragment.T.reset();
                premiumPreviewFragment.T.postScale(1.0f, premiumPreviewFragment.O / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.T.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.S.setLocalMatrix(premiumPreviewFragment.T);
                canvas.drawRoundRect(rectF2, L, L, premiumPreviewFragment.U);
                wqbVar = ((e) premiumPreviewFragment).resourceProvider;
                if (wqbVar != null) {
                    wqbVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = wqbVar2.a();
                } else {
                    o = brb.I.o();
                }
                if (o) {
                    float L2 = hm.L(1.0f);
                    premiumPreviewFragment.R.setStrokeWidth(L2);
                    canvas.save();
                    canvas.translate(rectF2.left, rectF2.top);
                    rectF2.offset(-rectF2.left, -rectF2.top);
                    float f = L2 / 2.0f;
                    rectF2.inset(f, f);
                    canvas.drawRoundRect(rectF2, L, L, premiumPreviewFragment.R);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    public vn8(ny0 ny0Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.s = ny0Var;
    }
}
