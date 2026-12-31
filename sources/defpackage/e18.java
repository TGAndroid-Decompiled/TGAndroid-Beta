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
public final class e18 extends View {
    public final int a;
    public final RectF b;
    public final wo c;
    public final c18 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public e18(Context context, int i) {
        super(context);
        this.b = new RectF();
        t43 t43Var = t43.f;
        wo woVar = new wo(false, false, false);
        this.c = woVar;
        this.e = new ArrayList();
        this.f = new int[]{2131624231, 2131624232, 2131624233, 2131624234, 2131624235};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        woVar.setCallback(this);
        woVar.r(false, true);
        woVar.w(pm.M(40.0f));
        woVar.x(pm.r1("fonts/num.otf"));
        woVar.s(pm.M(12.0f), pm.M(3.5f), 0);
        woVar.N = pm.q.x;
        woVar.u(-1);
        woVar.b = 17;
        this.d = new c18(this, (byte) 0);
    }

    public final void a(float f, c18 c18Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new c76(this, (byte) 11));
        this.r.addListener(new um4(this, f, c18Var, (byte) 2));
        this.r.setInterpolator(t43.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        pm.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new c18(this, (byte) 1));
    }

    public final void c(f18 f18Var) {
        this.b.set(f18Var.getX() - getX(), f18Var.getY() - getY(), (f18Var.getX() - getX()) + f18Var.getWidth(), (f18Var.getY() - getY()) + f18Var.getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        e18 e18Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float V1 = pm.V1(1.0f, 1.8f, e18Var.n);
        float f4 = 90.0f;
        int M = (int) (pm.M(90.0f) * V1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = e18Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = e18Var.b;
            if (i2 >= size) {
                break;
            }
            a79 a79Var = (a79) arrayList.get(i2);
            if (a79Var.e0 >= a79Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                a79Var.setBounds((int) (((pm.M(15.0f) * V1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) os2.i(pm.M(15.0f), V1, rectF.left, f5), (int) (rectF.centerY() + f5));
                a79Var.setAlpha((int) (e18Var.n * 255.0f));
                a79Var.draw(canvas2);
            }
            i2++;
        }
        canvas2.save();
        canvas2.translate(rectF.centerX(), rectF.top - pm.M(1.0f));
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = e18Var.h;
            if (i3 < arrayList2.size()) {
                d18 d18Var = (d18) arrayList2.get(i3);
                float f6 = d18Var.c;
                float f7 = d18Var.b;
                ImageReceiver imageReceiver = d18Var.f;
                float f8 = d18Var.i.f(z, f3);
                float e = d18Var.j.e(d18Var.h);
                float f9 = f4;
                float M2 = pm.M(23.0f) + d18Var.g.c;
                float M3 = pm.M(18.0f);
                float f10 = f;
                float f11 = f2;
                float f12 = f3;
                float V12 = pm.V1(0.0f, pm.V1(f3, 0.0f, e), Utilities.l(Math.min(pm.B1(f8, f3, 0.85f), pm.B1(f8, 0.0f, 0.12f))));
                Paint paint = d18Var.e;
                int i4 = (int) (V12 * f10);
                paint.setAlpha(i4);
                a79 a79Var2 = d18Var.d;
                if (a79Var2 != null) {
                    a79Var2.setAlpha(i4);
                }
                imageReceiver.setAlpha(V12);
                canvas2.save();
                double d = f8;
                float sin = (float) Math.sin(Math.pow(d, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
                float f13 = (f7 * f11) - f12;
                canvas2.translate(pm.M(4.0f) * f13, 0.0f);
                float f14 = 1.5f * ((f6 * f11) - f12);
                canvas2.rotate(f14);
                int i5 = i3;
                canvas2.translate(0.0f, ((float) Math.pow(d, 0.800000011920929d)) * (-pm.M(200.0f)));
                canvas2.translate(pm.M(5.0f) * sin * ((float) Math.pow(d, 0.5d)), 0.0f);
                canvas2.rotate(((float) (Math.sin((Math.pow(d, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d, 0.20000000298023224d)))) * (-6.0f));
                float V13 = pm.V1(0.4f, f12, V12);
                canvas2.scale(V13, V13);
                canvas2.translate((-M2) / f11, (-M3) / f11);
                float f15 = M3 / f11;
                canvas2.drawRoundRect(0.0f, 0.0f, M2, M3, f15, f15, paint);
                imageReceiver.g(canvas2);
                Canvas canvas3 = canvas2;
                d18Var.g.c(pm.M(18.0f), f15, V12, -1, canvas3);
                canvas2 = canvas3;
                canvas2.restore();
                if (a79Var2 != null) {
                    canvas2.save();
                    canvas2.translate(pm.M(4.0f) * f13, 0.0f);
                    canvas2.rotate(f14);
                    canvas2.translate(0.0f, (-pm.M(200.0f)) * ((float) Math.pow(d, 0.800000011920929d)));
                    canvas2.translate(sin * pm.M(5.0f) * ((float) Math.pow(d, 0.5d)), 0.0f);
                    int M4 = pm.M(f9);
                    int i6 = (-M4) / 2;
                    int i7 = M4 / 2;
                    a79Var2.setBounds(i6, pm.M(8.0f) + i6, i7, pm.M(8.0f) + i7);
                    a79Var2.draw(canvas2);
                    canvas2.restore();
                }
                if (f8 < 1.0f && e < 1.0f) {
                    i = i5;
                } else {
                    ((d18) arrayList2.get(i5)).f.J();
                    arrayList2.remove(i5);
                    i = i5 - 1;
                }
                i3 = i + 1;
                e18Var = this;
                f4 = f9;
                f = f10;
                f2 = f11;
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
