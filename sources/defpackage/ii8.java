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
public final class ii8 extends View {
    public final Paint a;
    public final wo b;
    public final TextPaint c;
    public StaticLayout d;
    public float e;
    public float f;
    public final wo h;
    public String n;
    public boolean r;
    public final un s;
    public boolean w;
    public int x;

    public ii8(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.r = false;
        t43 t43Var = t43.h;
        this.s = new un(this, 0L, 350L, t43Var);
        paint.setColor(2130706432);
        wo woVar = new wo(false, true, true);
        this.b = woVar;
        woVar.n(0.3f, 320L, t43Var);
        woVar.u(-1);
        woVar.w(pm.M(14.0f));
        woVar.x(pm.o());
        woVar.setCallback(this);
        woVar.t("0", true, true);
        Point point = pm.q;
        woVar.N = point.x;
        textPaint.setColor(-1);
        textPaint.setTextSize(pm.M(14.0f));
        textPaint.setTypeface(pm.o());
        c();
        wo woVar2 = new wo(false, true, true);
        this.h = woVar2;
        woVar2.n(0.3f, 320L, t43Var);
        woVar2.u(-1);
        woVar2.w(pm.M(14.0f));
        woVar2.x(pm.o());
        woVar2.setCallback(this);
        woVar2.t("0", true, true);
        woVar2.N = point.x;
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
        if (rf6.D0().B != null && !TextUtils.equals(this.n, rf6.D0().B.c)) {
            c();
        }
        if (rf6.a0) {
            i3 = max2;
        } else {
            i3 = max;
        }
        String format = String.format("%d", Integer.valueOf(i3));
        if (z && !this.w && !rf6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(format, z2, true);
        if (!rf6.a0) {
            max = max2;
        }
        String format2 = String.format("%d", Integer.valueOf(max));
        if (z && !this.w && !rf6.a0) {
            z3 = true;
        }
        this.h.t(format2, z3, true);
        this.w = !z;
    }

    public final void c() {
        this.n = rf6.D0().B.c;
        StaticLayout staticLayout = new StaticLayout(rf6.M0(2131747361, null).replace("%1$d", "").replace("%2$d", ""), this.c, pm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
        wo woVar = this.b;
        float c = woVar.c() + this.e;
        wo woVar2 = this.h;
        float c2 = woVar2.c() + c + pm.M(18.0f);
        float f3 = ((1.0f - f2) * (-pm.M(8.0f))) + this.x;
        RectF rectF = pm.P;
        rectF.set((getWidth() - c2) / 2.0f, pm.O(10.0f) + f3, (getWidth() + c2) / 2.0f, pm.O(33.0f) + f3);
        Paint paint = this.a;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * f2));
        canvas.drawRoundRect(rectF, pm.O(12.0f), pm.O(12.0f), paint);
        paint.setAlpha(alpha);
        canvas.save();
        canvas.translate(((getWidth() - c2) / 2.0f) + pm.M(9.0f), f3 + pm.M(9.5f));
        woVar.setBounds(0, 0, (int) woVar.c(), pm.M(23.0f));
        int i = (int) (f2 * 255.0f);
        woVar.C = i;
        woVar.draw(canvas);
        canvas.translate(woVar.c(), 0.0f);
        canvas.save();
        canvas.translate((-(this.d.getWidth() - this.e)) / 2.0f, ((this.f / 2.0f) + (pm.M(23.0f) - this.d.getHeight())) / 2.0f);
        this.c.setAlpha(i);
        this.d.draw(canvas);
        canvas.restore();
        canvas.translate(this.e, 0.0f);
        woVar2.setBounds(0, 0, (int) woVar2.c(), pm.M(23.0f));
        woVar2.C = i;
        woVar2.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.x = a.getCurrentActionBarHeight() + pm.m;
        this.b.N = size;
        this.h.N = size;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(43.0f) + this.x, 1073741824));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.b != drawable && this.h != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
