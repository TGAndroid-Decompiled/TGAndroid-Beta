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
public final class o58 extends View {
    public final int a;
    public final RectF b;
    public final uo c;
    public final m58 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public o58(Context context, int i) {
        super(context);
        this.b = new RectF();
        i63 i63Var = i63.f;
        uo uoVar = new uo(false, false, false);
        this.c = uoVar;
        this.e = new ArrayList();
        this.f = new int[]{2131624231, 2131624232, 2131624233, 2131624234, 2131624235};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        uoVar.setCallback(this);
        uoVar.r(false, true);
        uoVar.w(nm.M(40.0f));
        uoVar.x(nm.r1("fonts/num.otf"));
        uoVar.s(nm.M(12.0f), nm.M(3.5f), 0);
        uoVar.N = nm.q.x;
        uoVar.u(-1);
        uoVar.b = 17;
        this.d = new m58(this, (byte) 0);
    }

    public final void a(float f, m58 m58Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new na6(this, (byte) 11));
        this.r.addListener(new gp4(this, f, m58Var, (byte) 2));
        this.r.setInterpolator(i63.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        nm.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new m58(this, (byte) 1));
    }

    public final void c(p58 p58Var) {
        this.b.set(p58Var.getX() - getX(), p58Var.getY() - getY(), (p58Var.getX() - getX()) + p58Var.getWidth(), (p58Var.getY() - getY()) + p58Var.getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        o58 o58Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float V1 = nm.V1(1.0f, 1.8f, o58Var.n);
        float f4 = 90.0f;
        int M = (int) (nm.M(90.0f) * V1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = o58Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = o58Var.b;
            if (i2 >= size) {
                break;
            }
            ic9 ic9Var = (ic9) arrayList.get(i2);
            if (ic9Var.e0 >= ic9Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                ic9Var.setBounds((int) (((nm.M(15.0f) * V1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) eu2.i(nm.M(15.0f), V1, rectF.left, f5), (int) (rectF.centerY() + f5));
                ic9Var.setAlpha((int) (o58Var.n * 255.0f));
                ic9Var.draw(canvas2);
            }
            i2++;
        }
        canvas2.save();
        canvas2.translate(rectF.centerX(), rectF.top - nm.M(1.0f));
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = o58Var.h;
            if (i3 < arrayList2.size()) {
                n58 n58Var = (n58) arrayList2.get(i3);
                float f6 = n58Var.c;
                float f7 = n58Var.b;
                ImageReceiver imageReceiver = n58Var.f;
                float f8 = n58Var.i.f(z, f3);
                float e = n58Var.j.e(n58Var.h);
                float f9 = f4;
                float M2 = nm.M(23.0f) + n58Var.g.c;
                float M3 = nm.M(18.0f);
                float f10 = f;
                float f11 = f2;
                float f12 = f3;
                float V12 = nm.V1(0.0f, nm.V1(f3, 0.0f, e), Utilities.l(Math.min(nm.B1(f8, f3, 0.85f), nm.B1(f8, 0.0f, 0.12f))));
                Paint paint = n58Var.e;
                int i4 = (int) (V12 * f10);
                paint.setAlpha(i4);
                ic9 ic9Var2 = n58Var.d;
                if (ic9Var2 != null) {
                    ic9Var2.setAlpha(i4);
                }
                imageReceiver.setAlpha(V12);
                canvas2.save();
                double d = f8;
                float sin = (float) Math.sin(Math.pow(d, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
                float f13 = (f7 * f11) - f12;
                canvas2.translate(nm.M(4.0f) * f13, 0.0f);
                float f14 = 1.5f * ((f6 * f11) - f12);
                canvas2.rotate(f14);
                int i5 = i3;
                canvas2.translate(0.0f, ((float) Math.pow(d, 0.800000011920929d)) * (-nm.M(200.0f)));
                canvas2.translate(nm.M(5.0f) * sin * ((float) Math.pow(d, 0.5d)), 0.0f);
                canvas2.rotate(((float) (Math.sin((Math.pow(d, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d, 0.20000000298023224d)))) * (-6.0f));
                float V13 = nm.V1(0.4f, f12, V12);
                canvas2.scale(V13, V13);
                canvas2.translate((-M2) / f11, (-M3) / f11);
                float f15 = M3 / f11;
                canvas2.drawRoundRect(0.0f, 0.0f, M2, M3, f15, f15, paint);
                imageReceiver.g(canvas2);
                Canvas canvas3 = canvas2;
                n58Var.g.c(nm.M(18.0f), f15, V12, -1, canvas3);
                canvas2 = canvas3;
                canvas2.restore();
                if (ic9Var2 != null) {
                    canvas2.save();
                    canvas2.translate(nm.M(4.0f) * f13, 0.0f);
                    canvas2.rotate(f14);
                    canvas2.translate(0.0f, (-nm.M(200.0f)) * ((float) Math.pow(d, 0.800000011920929d)));
                    canvas2.translate(sin * nm.M(5.0f) * ((float) Math.pow(d, 0.5d)), 0.0f);
                    int M4 = nm.M(f9);
                    int i6 = (-M4) / 2;
                    int i7 = M4 / 2;
                    ic9Var2.setBounds(i6, nm.M(8.0f) + i6, i7, nm.M(8.0f) + i7);
                    ic9Var2.draw(canvas2);
                    canvas2.restore();
                }
                if (f8 < 1.0f && e < 1.0f) {
                    i = i5;
                } else {
                    ((n58) arrayList2.get(i5)).f.J();
                    arrayList2.remove(i5);
                    i = i5 - 1;
                }
                i3 = i + 1;
                o58Var = this;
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
