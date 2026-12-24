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
public final class c39 extends v59 {
    public final Drawable R;
    public final Drawable S;
    public final dxb T;
    public dxb U;
    public final Paint V;
    private final Path W;
    public float a0;
    public final DecimalFormat b0;

    public c39(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.V = paint;
        Path path = new Path();
        this.W = path;
        this.b0 = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
        this.R = o40.e(context, 2131232610);
        this.S = o40.e(context, 2131232611);
        this.T = new dxb(wi6.M0(2131744636, null).concat(":"), 11.0f, null);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(bm.O(1.16f));
        path.moveTo(0.0f, -bm.O(3.33f));
        path.lineTo(bm.O(3.16f), 0.0f);
        path.lineTo(0.0f, bm.O(3.33f));
        setBalance(0L);
    }

    @Override
    public final void b(Canvas canvas, float f) {
        Drawable drawable;
        float height = getHeight() / 2.0f;
        canvas.translate(0.0f, (-bm.M(20.0f)) * this.a0);
        float f2 = f * 0.85f;
        this.T.c(0.0f, height, f2, this.F, canvas);
        canvas.translate(this.T.j() + bm.M(4.0f), 0.0f);
        if (!this.G && this.H < 0.8f) {
            drawable = this.R;
        } else {
            drawable = this.S;
        }
        int M = bm.M(13.0f);
        int i = ((int) height) - (M / 2);
        drawable.setBounds(0, i, M, i + M);
        drawable.setAlpha((int) (255.0f * f));
        drawable.draw(canvas);
        canvas.translate(bm.M(2.0f) + M, 0.0f);
        this.U.c(0.0f, height, f, this.F, canvas);
        canvas.translate(bm.O(4.8f) + this.U.j(), height);
        int p1 = p0c.p1(f2, this.F);
        Paint paint = this.V;
        paint.setColor(p1);
        canvas.drawPath(this.W, paint);
    }

    @Override
    public final float c(float f) {
        dxb dxbVar = this.T;
        dxbVar.p = -1.0f;
        this.U.p = -1.0f;
        float max = Math.max(0.0f, f - bm.M(43.0f));
        dxbVar.p = Math.max(0.0f, max - this.U.j());
        this.U.p = Math.max(0.0f, max - dxbVar.j());
        return this.U.j() + dxbVar.j() + bm.M(27.0f);
    }

    public void setBalance(long j) {
        String format = this.b0.format(new BigDecimal(c.v(j, false)));
        this.U = new dxb(format, 11.0f, bm.o());
        setContentDescription(wi6.M0(2131744636, null) + ": " + format);
        invalidate();
    }

    public void setEjectProgress(float f) {
        if (this.a0 == f) {
            return;
        }
        this.a0 = f;
        invalidate();
    }
}
