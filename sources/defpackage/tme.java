package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
public final class tme extends View {
    public final Paint a;
    public final hp b;
    public boolean c;

    public tme(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = true;
        paint.setColor(Integer.MIN_VALUE);
        hp hpVar = new hp(false, true, true);
        this.b = hpVar;
        hpVar.n(0.2f, 200L, d93.h);
        hpVar.w(an.M(13.0f));
        hpVar.u(-1);
        hpVar.x(an.o());
        hpVar.setCallback(this);
        hpVar.b = 1;
        StringBuilder sb = new StringBuilder(8);
        sb.append("00:00:00");
        if (!TextUtils.equals(sb, hpVar.i)) {
            hpVar.a();
            hpVar.t(sb, false, true);
        }
    }

    public final void a(boolean z) {
        if (!this.c && z) {
            return;
        }
        this.c = false;
        animate().cancel();
        if (z) {
            g19.u(animate().translationY(an.M(6.0f)).alpha(0.0f).scaleX(0.8f).scaleY(0.8f), d93.h, 220L);
            return;
        }
        setTranslationY(an.M(6.0f));
        setScaleX(0.8f);
        setScaleY(0.8f);
        setAlpha(0.0f);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        hp hpVar = this.b;
        float c = hpVar.c();
        RectF rectF = an.P;
        rectF.set(((getWidth() - c) / 2.0f) - an.M(6.0f), an.M(2.0f), ((getWidth() + c) / 2.0f) + an.M(6.0f), an.M(23.0f));
        canvas.drawRoundRect(rectF, an.M(5.0f), an.M(5.0f), this.a);
        hpVar.setBounds((int) rectF.left, ((int) rectF.top) - an.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        hpVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(25.0f), 1073741824));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.b != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
