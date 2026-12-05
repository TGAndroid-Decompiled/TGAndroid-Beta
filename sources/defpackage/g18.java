package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class g18 extends View {
    public final int a;
    public final RectF b;
    public final un c;
    public final e18 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public g18(Context context, int i) {
        super(context);
        this.b = new RectF();
        j63 j63Var = j63.f;
        un unVar = new un(false, false, false);
        this.c = unVar;
        this.e = new ArrayList();
        this.f = new int[]{2131624216, 2131624217, 2131624218, 2131624219, 2131624220};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        unVar.setCallback(this);
        unVar.r(false, true);
        unVar.w(pl.M(40.0f));
        unVar.x(pl.p1("fonts/num.otf"));
        unVar.s(pl.M(12.0f), pl.M(3.5f), 0);
        unVar.N = pl.q.x;
        unVar.u(-1);
        unVar.b = 17;
        this.d = new e18(this, (byte) 0);
    }

    public final void a(float f, e18 e18Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new pd6(this, (byte) 5));
        this.r.addListener(new qn4(this, f, e18Var, (byte) 2));
        this.r.setInterpolator(j63.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        pl.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new e18(this, (byte) 1));
    }

    public final void c(h18 h18Var) {
        this.b.set(h18Var.getX() - getX(), h18Var.getY() - getY(), (h18Var.getX() - getX()) + h18Var.getWidth(), (h18Var.getY() - getY()) + h18Var.getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        g18 g18Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float T1 = pl.T1(1.0f, 1.8f, g18Var.n);
        float f4 = 90.0f;
        int M = (int) (pl.M(90.0f) * T1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = g18Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = g18Var.b;
            if (i2 >= size) {
                break;
            }
            u89 u89Var = (u89) arrayList.get(i2);
            if (u89Var.b0 >= u89Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                u89Var.setBounds((int) (((pl.M(15.0f) * T1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) zt2.h(pl.M(15.0f), T1, rectF.left, f5), (int) (rectF.centerY() + f5));
                u89Var.setAlpha((int) (g18Var.n * 255.0f));
                u89Var.draw(canvas2);
            }
            i2++;
        }
        canvas2.save();
        canvas2.translate(rectF.centerX(), rectF.top - pl.M(1.0f));
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = g18Var.h;
            if (i3 < arrayList2.size()) {
                f18 f18Var = (f18) arrayList2.get(i3);
                float f6 = f18Var.c;
                float f7 = f18Var.b;
                ImageReceiver imageReceiver = f18Var.f;
                float e = f18Var.i.e(z, f3);
                float d = f18Var.j.d(f18Var.h);
                float f8 = f4;
                float M2 = pl.M(23.0f) + f18Var.g.c;
                float M3 = pl.M(18.0f);
                float f9 = f;
                float f10 = f2;
                float f11 = f3;
                float T12 = pl.T1(0.0f, pl.T1(f3, 0.0f, d), Utilities.l(Math.min(pl.z1(e, f3, 0.85f), pl.z1(e, 0.0f, 0.12f))));
                Paint paint = f18Var.e;
                int i4 = (int) (T12 * f9);
                paint.setAlpha(i4);
                u89 u89Var2 = f18Var.d;
                if (u89Var2 != null) {
                    u89Var2.setAlpha(i4);
                }
                imageReceiver.setAlpha(T12);
                canvas2.save();
                double d2 = e;
                float sin = (float) Math.sin(Math.pow(d2, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
                float f12 = (f7 * f10) - f11;
                canvas2.translate(pl.M(4.0f) * f12, 0.0f);
                float f13 = 1.5f * ((f6 * f10) - f11);
                canvas2.rotate(f13);
                int i5 = i3;
                canvas2.translate(0.0f, ((float) Math.pow(d2, 0.800000011920929d)) * (-pl.M(200.0f)));
                canvas2.translate(pl.M(5.0f) * sin * ((float) Math.pow(d2, 0.5d)), 0.0f);
                canvas2.rotate(((float) (Math.sin((Math.pow(d2, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d2, 0.20000000298023224d)))) * (-6.0f));
                float T13 = pl.T1(0.4f, f11, T12);
                canvas2.scale(T13, T13);
                canvas2.translate((-M2) / f10, (-M3) / f10);
                float f14 = M3 / f10;
                canvas2.drawRoundRect(0.0f, 0.0f, M2, M3, f14, f14, paint);
                imageReceiver.h(canvas2, null);
                Canvas canvas3 = canvas2;
                f18Var.g.c(pl.M(18.0f), f14, T12, -1, canvas3);
                canvas2 = canvas3;
                canvas2.restore();
                if (u89Var2 != null) {
                    canvas2.save();
                    canvas2.translate(pl.M(4.0f) * f12, 0.0f);
                    canvas2.rotate(f13);
                    canvas2.translate(0.0f, (-pl.M(200.0f)) * ((float) Math.pow(d2, 0.800000011920929d)));
                    canvas2.translate(sin * pl.M(5.0f) * ((float) Math.pow(d2, 0.5d)), 0.0f);
                    int M4 = pl.M(f8);
                    int i6 = (-M4) / 2;
                    int i7 = M4 / 2;
                    u89Var2.setBounds(i6, pl.M(8.0f) + i6, i7, pl.M(8.0f) + i7);
                    u89Var2.draw(canvas2);
                    canvas2.restore();
                }
                if (e < 1.0f && d < 1.0f) {
                    i = i5;
                } else {
                    ((f18) arrayList2.get(i5)).f.K();
                    arrayList2.remove(i5);
                    i = i5 - 1;
                }
                i3 = i + 1;
                g18Var = this;
                f4 = f8;
                f = f9;
                f2 = f10;
                f3 = 1.0f;
                z = false;
            } else {
                canvas2.restore();
                return;
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.c && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
