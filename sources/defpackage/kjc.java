package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
public final class kjc extends View {
    public final Paint a;
    public final io b;
    public boolean c;

    public kjc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = true;
        paint.setColor(Integer.MIN_VALUE);
        io ioVar = new io(false, true, true);
        this.b = ioVar;
        ioVar.n(0.2f, 200L, r53.h);
        ioVar.w(hm.L(13.0f));
        ioVar.u(-1);
        ioVar.x(hm.o());
        ioVar.setCallback(this);
        ioVar.b = 1;
        StringBuilder sb = new StringBuilder(8);
        sb.append("00:00:00");
        if (!TextUtils.equals(sb, ioVar.i)) {
            ioVar.a();
            ioVar.t(sb, false, true);
        }
    }

    public final void a(boolean z) {
        if (!this.c && z) {
            return;
        }
        this.c = false;
        animate().cancel();
        if (z) {
            um8.t(animate().translationY(hm.L(6.0f)).alpha(0.0f).scaleX(0.8f).scaleY(0.8f), r53.h, 220L);
            return;
        }
        setTranslationY(hm.L(6.0f));
        setScaleX(0.8f);
        setScaleY(0.8f);
        setAlpha(0.0f);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        io ioVar = this.b;
        float c = ioVar.c();
        RectF rectF = hm.P;
        rectF.set(((getWidth() - c) / 2.0f) - hm.L(6.0f), hm.L(2.0f), ((getWidth() + c) / 2.0f) + hm.L(6.0f), hm.L(23.0f));
        canvas.drawRoundRect(rectF, hm.L(5.0f), hm.L(5.0f), this.a);
        ioVar.setBounds((int) rectF.left, ((int) rectF.top) - hm.L(1.0f), (int) rectF.right, (int) rectF.bottom);
        ioVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(25.0f), 1073741824));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.b != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
