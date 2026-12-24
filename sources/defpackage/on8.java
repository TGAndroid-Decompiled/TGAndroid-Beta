package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.ActionBar.a;
public final class on8 extends View {
    public final Paint a;
    public final io b;
    public final TextPaint c;
    public StaticLayout d;
    public float e;
    public float f;
    public final io h;
    public String n;
    public boolean r;
    public final gn s;
    public boolean w;
    public int x;

    public on8(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.r = false;
        a73 a73Var = a73.h;
        this.s = new gn(this, 0L, 350L, a73Var);
        paint.setColor(2130706432);
        io ioVar = new io(false, true, true);
        this.b = ioVar;
        ioVar.n(0.3f, 320L, a73Var);
        ioVar.u(-1);
        ioVar.w(bm.M(14.0f));
        ioVar.x(bm.o());
        ioVar.setCallback(this);
        ioVar.t("0", true, true);
        Point point = bm.q;
        ioVar.N = point.x;
        textPaint.setColor(-1);
        textPaint.setTextSize(bm.M(14.0f));
        textPaint.setTypeface(bm.o());
        c();
        io ioVar2 = new io(false, true, true);
        this.h = ioVar2;
        ioVar2.n(0.3f, 320L, a73Var);
        ioVar2.u(-1);
        ioVar2.w(bm.M(14.0f));
        ioVar2.x(bm.o());
        ioVar2.setCallback(this);
        ioVar2.t("0", true, true);
        ioVar2.N = point.x;
    }

    public final void a(int i, int i2) {
        b(i, i2, true);
    }

    public final void b(int i, int i2, boolean z) {
        int i3;
        boolean z2;
        boolean z3 = false;
        int max = Math.max(0, i);
        int max2 = Math.max(max, i2);
        if (wi6.D0().B != null && !TextUtils.equals(this.n, wi6.D0().B.c)) {
            c();
        }
        if (wi6.a0) {
            i3 = max2;
        } else {
            i3 = max;
        }
        String format = String.format("%d", Integer.valueOf(i3));
        if (z && !this.w && !wi6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(format, z2, true);
        if (!wi6.a0) {
            max = max2;
        }
        String format2 = String.format("%d", Integer.valueOf(max));
        if (z && !this.w && !wi6.a0) {
            z3 = true;
        }
        this.h.t(format2, z3, true);
        this.w = !z;
    }

    public final void c() {
        this.n = wi6.D0().B.c;
        StaticLayout staticLayout = new StaticLayout(wi6.M0(2131747422, null).replace("%1$d", "").replace("%2$d", ""), this.c, bm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.d = staticLayout;
        if (staticLayout.getLineCount() >= 1) {
            this.e = this.d.getLineWidth(0);
            this.f = this.d.getLineDescent(0);
            return;
        }
        this.e = 0.0f;
        this.f = 0.0f;
    }

    public final void d(boolean z, boolean z2) {
        float f;
        if (this.r != z) {
            this.r = z;
            if (!z) {
                this.w = true;
            }
            if (!z2) {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                this.s.f(true, f);
            }
            invalidate();
        }
    }

    @Override
    public final boolean isShown() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.s.f(false, f);
        if (f2 <= 0.0f) {
            return;
        }
        io ioVar = this.b;
        float c = ioVar.c() + this.e;
        io ioVar2 = this.h;
        float c2 = ioVar2.c() + c + bm.M(18.0f);
        float f3 = ((1.0f - f2) * (-bm.M(8.0f))) + this.x;
        RectF rectF = bm.P;
        rectF.set((getWidth() - c2) / 2.0f, bm.O(10.0f) + f3, (getWidth() + c2) / 2.0f, bm.O(33.0f) + f3);
        Paint paint = this.a;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * f2));
        canvas.drawRoundRect(rectF, bm.O(12.0f), bm.O(12.0f), paint);
        paint.setAlpha(alpha);
        canvas.save();
        canvas.translate(((getWidth() - c2) / 2.0f) + bm.M(9.0f), f3 + bm.M(9.5f));
        ioVar.setBounds(0, 0, (int) ioVar.c(), bm.M(23.0f));
        int i = (int) (f2 * 255.0f);
        ioVar.C = i;
        ioVar.draw(canvas);
        canvas.translate(ioVar.c(), 0.0f);
        canvas.save();
        canvas.translate((-(this.d.getWidth() - this.e)) / 2.0f, ((this.f / 2.0f) + (bm.M(23.0f) - this.d.getHeight())) / 2.0f);
        this.c.setAlpha(i);
        this.d.draw(canvas);
        canvas.restore();
        canvas.translate(this.e, 0.0f);
        ioVar2.setBounds(0, 0, (int) ioVar2.c(), bm.M(23.0f));
        ioVar2.C = i;
        ioVar2.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.x = a.getCurrentActionBarHeight() + bm.m;
        this.b.N = size;
        this.h.N = size;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(43.0f) + this.x, 1073741824));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.b != drawable && this.h != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
