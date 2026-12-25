package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
public final class c2d extends View {
    public final Paint a;
    public final jp b;
    public boolean c;

    public c2d(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = true;
        paint.setColor(Integer.MIN_VALUE);
        jp jpVar = new jp(false, true, true);
        this.b = jpVar;
        jpVar.n(0.2f, 200L, k93.h);
        jpVar.w(cn.M(13.0f));
        jpVar.u(-1);
        jpVar.x(cn.o());
        jpVar.setCallback(this);
        jpVar.b = 1;
        StringBuilder sb = new StringBuilder(8);
        sb.append("00:00:00");
        if (!TextUtils.equals(sb, jpVar.i)) {
            jpVar.a();
            jpVar.t(sb, false, true);
        }
    }

    public final void a(boolean z) {
        if (!this.c && z) {
            return;
        }
        this.c = false;
        animate().cancel();
        if (z) {
            k09.u(animate().translationY(cn.M(6.0f)).alpha(0.0f).scaleX(0.8f).scaleY(0.8f), k93.h, 220L);
            return;
        }
        setTranslationY(cn.M(6.0f));
        setScaleX(0.8f);
        setScaleY(0.8f);
        setAlpha(0.0f);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        jp jpVar = this.b;
        float c = jpVar.c();
        RectF rectF = cn.P;
        rectF.set(((getWidth() - c) / 2.0f) - cn.M(6.0f), cn.M(2.0f), ((getWidth() + c) / 2.0f) + cn.M(6.0f), cn.M(23.0f));
        canvas.drawRoundRect(rectF, cn.M(5.0f), cn.M(5.0f), this.a);
        jpVar.setBounds((int) rectF.left, ((int) rectF.top) - cn.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        jpVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(25.0f), 1073741824));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.b != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
