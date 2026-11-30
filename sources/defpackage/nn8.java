package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class nn8 extends bn8 {
    public final byte r = 1;
    public final k99 s;

    public nn8(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        kqb kqbVar;
        boolean o;
        kqb kqbVar2;
        byte b = this.r;
        k99 k99Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = gl.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                on8 on8Var = (on8) ((ox0) k99Var).d;
                on8Var.k2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, on8Var.Z1);
                canvas.drawRoundRect(rectF, gl.M(8.0f), gl.M(8.0f), on8Var.k2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = gl.M(10.0f);
                RectF rectF2 = gl.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) k99Var).c;
                premiumPreviewFragment.T.reset();
                premiumPreviewFragment.T.postScale(1.0f, premiumPreviewFragment.O / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.T.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.S.setLocalMatrix(premiumPreviewFragment.T);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                kqbVar = ((e) premiumPreviewFragment).resourceProvider;
                if (kqbVar != null) {
                    kqbVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = kqbVar2.a();
                } else {
                    o = pqb.I.o();
                }
                if (o) {
                    float M2 = gl.M(1.0f);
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

    public nn8(ox0 ox0Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.s = ox0Var;
    }
}
