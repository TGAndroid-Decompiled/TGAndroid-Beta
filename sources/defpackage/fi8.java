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
public final class fi8 extends View {
    public final Paint a;
    public final un b;
    public final TextPaint c;
    public StaticLayout d;
    public float e;
    public float f;
    public final un h;
    public String n;
    public boolean r;
    public final um s;
    public boolean w;
    public int x;

    public fi8(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.r = false;
        k63 k63Var = k63.h;
        this.s = new um(this, 0L, 350L, k63Var);
        paint.setColor(2130706432);
        un unVar = new un(false, true, true);
        this.b = unVar;
        unVar.n(0.3f, 320L, k63Var);
        unVar.u(-1);
        unVar.w(pl.M(14.0f));
        unVar.x(pl.o());
        unVar.setCallback(this);
        unVar.t("0", true, true);
        Point point = pl.q;
        unVar.N = point.x;
        textPaint.setColor(-1);
        textPaint.setTextSize(pl.M(14.0f));
        textPaint.setTypeface(pl.o());
        c();
        un unVar2 = new un(false, true, true);
        this.h = unVar2;
        unVar2.n(0.3f, 320L, k63Var);
        unVar2.u(-1);
        unVar2.w(pl.M(14.0f));
        unVar2.x(pl.o());
        unVar2.setCallback(this);
        unVar2.t("0", true, true);
        unVar2.N = point.x;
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
        if (qf6.D0().B != null && !TextUtils.equals(this.n, qf6.D0().B.c)) {
            c();
        }
        if (qf6.a0) {
            i3 = max2;
        } else {
            i3 = max;
        }
        String format = String.format("%d", Integer.valueOf(i3));
        if (z && !this.w && !qf6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(format, z2, true);
        if (!qf6.a0) {
            max = max2;
        }
        String format2 = String.format("%d", Integer.valueOf(max));
        if (z && !this.w && !qf6.a0) {
            z3 = true;
        }
        this.h.t(format2, z3, true);
        this.w = !z;
    }

    public final void c() {
        this.n = qf6.D0().B.c;
        StaticLayout staticLayout = new StaticLayout(qf6.M0(2131747543, null).replace("%1$d", "").replace("%2$d", ""), this.c, pl.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
                this.s.e(true, f);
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
        float e = this.s.e(false, f);
        if (e <= 0.0f) {
            return;
        }
        un unVar = this.b;
        float c = unVar.c() + this.e;
        un unVar2 = this.h;
        float c2 = unVar2.c() + c + pl.M(18.0f);
        float f2 = ((1.0f - e) * (-pl.M(8.0f))) + this.x;
        RectF rectF = pl.P;
        rectF.set((getWidth() - c2) / 2.0f, pl.O(10.0f) + f2, (getWidth() + c2) / 2.0f, pl.O(33.0f) + f2);
        Paint paint = this.a;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * e));
        canvas.drawRoundRect(rectF, pl.O(12.0f), pl.O(12.0f), paint);
        paint.setAlpha(alpha);
        canvas.save();
        canvas.translate(((getWidth() - c2) / 2.0f) + pl.M(9.0f), f2 + pl.M(9.5f));
        unVar.setBounds(0, 0, (int) unVar.c(), pl.M(23.0f));
        int i = (int) (e * 255.0f);
        unVar.C = i;
        unVar.draw(canvas);
        canvas.translate(unVar.c(), 0.0f);
        canvas.save();
        canvas.translate((-(this.d.getWidth() - this.e)) / 2.0f, ((this.f / 2.0f) + (pl.M(23.0f) - this.d.getHeight())) / 2.0f);
        this.c.setAlpha(i);
        this.d.draw(canvas);
        canvas.restore();
        canvas.translate(this.e, 0.0f);
        unVar2.setBounds(0, 0, (int) unVar2.c(), pl.M(23.0f));
        unVar2.C = i;
        unVar2.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.x = a.getCurrentActionBarHeight() + pl.m;
        this.b.N = size;
        this.h.N = size;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), op8.E(43.0f, this.x, 1073741824));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.b != drawable && this.h != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
