package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
public final class d1d extends View {
    public final Paint a;
    public final jo b;
    public boolean c;

    public d1d(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = true;
        paint.setColor(Integer.MIN_VALUE);
        jo joVar = new jo(false, true, true);
        this.b = joVar;
        joVar.n(0.2f, 200L, i83.h);
        joVar.w(cm.M(13.0f));
        joVar.u(-1);
        joVar.x(cm.o());
        joVar.setCallback(this);
        joVar.b = 1;
        StringBuilder sb = new StringBuilder(8);
        sb.append("00:00:00");
        if (!TextUtils.equals(sb, joVar.i)) {
            joVar.a();
            joVar.t(sb, false, true);
        }
    }

    public final void a(boolean z) {
        if (!this.c && z) {
            return;
        }
        this.c = false;
        animate().cancel();
        if (z) {
            wz8.u(animate().translationY(cm.M(6.0f)).alpha(0.0f).scaleX(0.8f).scaleY(0.8f), i83.h, 220L);
            return;
        }
        setTranslationY(cm.M(6.0f));
        setScaleX(0.8f);
        setScaleY(0.8f);
        setAlpha(0.0f);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        jo joVar = this.b;
        float c = joVar.c();
        RectF rectF = cm.P;
        rectF.set(((getWidth() - c) / 2.0f) - cm.M(6.0f), cm.M(2.0f), ((getWidth() + c) / 2.0f) + cm.M(6.0f), cm.M(23.0f));
        canvas.drawRoundRect(rectF, cm.M(5.0f), cm.M(5.0f), this.a);
        joVar.setBounds((int) rectF.left, ((int) rectF.top) - cm.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        joVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(25.0f), 1073741824));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.b != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
