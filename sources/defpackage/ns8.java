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
public final class ns8 extends View {
    public final Paint a;
    public final jo b;
    public final TextPaint c;
    public StaticLayout d;
    public float e;
    public float f;
    public final jo h;
    public String n;
    public boolean r;
    public final hn s;
    public boolean w;
    public int x;

    public ns8(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.r = false;
        i83 i83Var = i83.h;
        this.s = new hn(this, 0L, 350L, i83Var);
        paint.setColor(2130706432);
        jo joVar = new jo(false, true, true);
        this.b = joVar;
        joVar.n(0.3f, 320L, i83Var);
        joVar.u(-1);
        joVar.w(cm.M(14.0f));
        joVar.x(cm.o());
        joVar.setCallback(this);
        joVar.t("0", true, true);
        Point point = cm.q;
        joVar.N = point.x;
        textPaint.setColor(-1);
        textPaint.setTextSize(cm.M(14.0f));
        textPaint.setTypeface(cm.o());
        c();
        jo joVar2 = new jo(false, true, true);
        this.h = joVar2;
        joVar2.n(0.3f, 320L, i83Var);
        joVar2.u(-1);
        joVar2.w(cm.M(14.0f));
        joVar2.x(cm.o());
        joVar2.setCallback(this);
        joVar2.t("0", true, true);
        joVar2.N = point.x;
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
        if (on6.D0().B != null && !TextUtils.equals(this.n, on6.D0().B.c)) {
            c();
        }
        if (on6.a0) {
            i3 = max2;
        } else {
            i3 = max;
        }
        String format = String.format("%d", Integer.valueOf(i3));
        if (z && !this.w && !on6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(format, z2, true);
        if (!on6.a0) {
            max = max2;
        }
        String format2 = String.format("%d", Integer.valueOf(max));
        if (z && !this.w && !on6.a0) {
            z3 = true;
        }
        this.h.t(format2, z3, true);
        this.w = !z;
    }

    public final void c() {
        this.n = on6.D0().B.c;
        StaticLayout staticLayout = new StaticLayout(on6.M0(2131747435, null).replace("%1$d", "").replace("%2$d", ""), this.c, cm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
        jo joVar = this.b;
        float c = joVar.c() + this.e;
        jo joVar2 = this.h;
        float c2 = joVar2.c() + c + cm.M(18.0f);
        float f2 = ((1.0f - e) * (-cm.M(8.0f))) + this.x;
        RectF rectF = cm.P;
        rectF.set((getWidth() - c2) / 2.0f, cm.O(10.0f) + f2, (getWidth() + c2) / 2.0f, cm.O(33.0f) + f2);
        Paint paint = this.a;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * e));
        canvas.drawRoundRect(rectF, cm.O(12.0f), cm.O(12.0f), paint);
        paint.setAlpha(alpha);
        canvas.save();
        canvas.translate(((getWidth() - c2) / 2.0f) + cm.M(9.0f), f2 + cm.M(9.5f));
        joVar.setBounds(0, 0, (int) joVar.c(), cm.M(23.0f));
        int i = (int) (e * 255.0f);
        joVar.C = i;
        joVar.draw(canvas);
        canvas.translate(joVar.c(), 0.0f);
        canvas.save();
        canvas.translate((-(this.d.getWidth() - this.e)) / 2.0f, ((this.f / 2.0f) + (cm.M(23.0f) - this.d.getHeight())) / 2.0f);
        this.c.setAlpha(i);
        this.d.draw(canvas);
        canvas.restore();
        canvas.translate(this.e, 0.0f);
        joVar2.setBounds(0, 0, (int) joVar2.c(), cm.M(23.0f));
        joVar2.C = i;
        joVar2.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.x = a.getCurrentActionBarHeight() + cm.m;
        this.b.N = size;
        this.h.N = size;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(43.0f) + this.x, 1073741824));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.b != drawable && this.h != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
