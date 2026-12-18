package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.telegram.ui.Wallet.c;
public final class j89 extends ta9 {
    public final Drawable U;
    public final Drawable V;
    public final y2c W;
    public y2c a0;
    public final Paint b0;
    private final Path c0;
    public float d0;
    public final DecimalFormat e0;

    public j89(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.b0 = paint;
        Path path = new Path();
        this.c0 = path;
        this.e0 = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
        this.U = y40.e(context, 2131232610);
        this.V = y40.e(context, 2131232611);
        this.W = new y2c(on6.M0(2131744679, null).concat(":"), 11.0f, null);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(cm.O(1.16f));
        path.moveTo(0.0f, -cm.O(3.33f));
        path.lineTo(cm.O(3.16f), 0.0f);
        path.lineTo(0.0f, cm.O(3.33f));
        setBalance(0L);
    }

    @Override
    public final void b(Canvas canvas, float f) {
        Drawable drawable;
        float height = getHeight() / 2.0f;
        canvas.translate(0.0f, (-cm.M(20.0f)) * this.d0);
        float f2 = f * 0.85f;
        this.W.c(0.0f, height, f2, this.I, canvas);
        canvas.translate(this.W.j() + cm.M(4.0f), 0.0f);
        if (!this.J && this.K < 0.8f) {
            drawable = this.U;
        } else {
            drawable = this.V;
        }
        int M = cm.M(13.0f);
        int i = ((int) height) - (M / 2);
        drawable.setBounds(0, i, M, i + M);
        drawable.setAlpha((int) (255.0f * f));
        drawable.draw(canvas);
        canvas.translate(cm.M(2.0f) + M, 0.0f);
        this.a0.c(0.0f, height, f, this.I, canvas);
        canvas.translate(cm.O(4.8f) + this.a0.j(), height);
        int p1 = j6c.p1(f2, this.I);
        Paint paint = this.b0;
        paint.setColor(p1);
        canvas.drawPath(this.c0, paint);
    }

    @Override
    public final float c(float f) {
        y2c y2cVar = this.W;
        y2cVar.p = -1.0f;
        this.a0.p = -1.0f;
        float max = Math.max(0.0f, f - cm.M(43.0f));
        y2cVar.p = Math.max(0.0f, max - this.a0.j());
        this.a0.p = Math.max(0.0f, max - y2cVar.j());
        return this.a0.j() + y2cVar.j() + cm.M(27.0f);
    }

    public void setBalance(long j) {
        String format = this.e0.format(new BigDecimal(c.t(j, false)));
        this.a0 = new y2c(format, 11.0f, cm.o());
        setContentDescription(on6.M0(2131744679, null) + ": " + format);
        invalidate();
    }

    public void setEjectProgress(float f) {
        if (this.d0 == f) {
            return;
        }
        this.d0 = f;
        invalidate();
    }
}
