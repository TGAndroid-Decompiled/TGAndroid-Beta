package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
public final class kmc extends View {
    public final Paint a;
    public final tn b;
    public boolean c;

    public kmc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = true;
        paint.setColor(Integer.MIN_VALUE);
        tn tnVar = new tn(false, true, true);
        this.b = tnVar;
        tnVar.n(0.2f, 200L, j63.h);
        tnVar.w(ol.M(13.0f));
        tnVar.u(-1);
        tnVar.x(ol.o());
        tnVar.setCallback(this);
        tnVar.b = 1;
        StringBuilder sb = new StringBuilder(8);
        sb.append("00:00:00");
        if (!TextUtils.equals(sb, tnVar.i)) {
            tnVar.a();
            tnVar.t(sb, false, true);
        }
    }

    public final void a(boolean z) {
        if (!this.c && z) {
            return;
        }
        this.c = false;
        animate().cancel();
        if (z) {
            np8.t(animate().translationY(ol.M(6.0f)).alpha(0.0f).scaleX(0.8f).scaleY(0.8f), j63.h, 220L);
            return;
        }
        setTranslationY(ol.M(6.0f));
        setScaleX(0.8f);
        setScaleY(0.8f);
        setAlpha(0.0f);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        tn tnVar = this.b;
        float c = tnVar.c();
        RectF rectF = ol.P;
        rectF.set(((getWidth() - c) / 2.0f) - ol.M(6.0f), ol.M(2.0f), ((getWidth() + c) / 2.0f) + ol.M(6.0f), ol.M(23.0f));
        canvas.drawRoundRect(rectF, ol.M(5.0f), ol.M(5.0f), this.a);
        tnVar.setBounds((int) rectF.left, ((int) rectF.top) - ol.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        tnVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(25.0f), 1073741824));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.b != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
