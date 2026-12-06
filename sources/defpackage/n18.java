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
public final class n18 extends View {
    public final int a;
    public final RectF b;
    public final zn c;
    public final l18 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public n18(Context context, int i) {
        super(context);
        this.b = new RectF();
        n63 n63Var = n63.f;
        zn znVar = new zn(false, false, false);
        this.c = znVar;
        this.e = new ArrayList();
        this.f = new int[]{2131624217, 2131624218, 2131624219, 2131624220, 2131624221};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        znVar.setCallback(this);
        znVar.r(false, true);
        znVar.w(ul.M(40.0f));
        znVar.x(ul.p1("fonts/num.otf"));
        znVar.s(ul.M(12.0f), ul.M(3.5f), 0);
        znVar.N = ul.q.x;
        znVar.u(-1);
        znVar.b = 17;
        this.d = new l18(this, (byte) 0);
    }

    public final void a(float f, l18 l18Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new ud6(this, (byte) 5));
        this.r.addListener(new rn4(this, f, l18Var, (byte) 2));
        this.r.setInterpolator(n63.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        ul.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new l18(this, (byte) 1));
    }

    public final void c(o18 o18Var) {
        this.b.set(o18Var.getX() - getX(), o18Var.getY() - getY(), (o18Var.getX() - getX()) + o18Var.getWidth(), (o18Var.getY() - getY()) + o18Var.getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        n18 n18Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float T1 = ul.T1(1.0f, 1.8f, n18Var.n);
        float f4 = 90.0f;
        int M = (int) (ul.M(90.0f) * T1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = n18Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = n18Var.b;
            if (i2 >= size) {
                break;
            }
            d99 d99Var = (d99) arrayList.get(i2);
            if (d99Var.b0 >= d99Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                d99Var.setBounds((int) (((ul.M(15.0f) * T1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) gu2.g(ul.M(15.0f), T1, rectF.left, f5), (int) (rectF.centerY() + f5));
                d99Var.setAlpha((int) (n18Var.n * 255.0f));
                d99Var.draw(canvas2);
            }
            i2++;
        }
        canvas2.save();
        canvas2.translate(rectF.centerX(), rectF.top - ul.M(1.0f));
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = n18Var.h;
            if (i3 < arrayList2.size()) {
                m18 m18Var = (m18) arrayList2.get(i3);
                float f6 = m18Var.c;
                float f7 = m18Var.b;
                ImageReceiver imageReceiver = m18Var.f;
                float e = m18Var.i.e(z, f3);
                float d = m18Var.j.d(m18Var.h);
                float f8 = f4;
                float M2 = ul.M(23.0f) + m18Var.g.c;
                float M3 = ul.M(18.0f);
                float f9 = f;
                float f10 = f2;
                float f11 = f3;
                float T12 = ul.T1(0.0f, ul.T1(f3, 0.0f, d), Utilities.l(Math.min(ul.z1(e, f3, 0.85f), ul.z1(e, 0.0f, 0.12f))));
                Paint paint = m18Var.e;
                int i4 = (int) (T12 * f9);
                paint.setAlpha(i4);
                d99 d99Var2 = m18Var.d;
                if (d99Var2 != null) {
                    d99Var2.setAlpha(i4);
                }
                imageReceiver.setAlpha(T12);
                canvas2.save();
                double d2 = e;
                float sin = (float) Math.sin(Math.pow(d2, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
                float f12 = (f7 * f10) - f11;
                canvas2.translate(ul.M(4.0f) * f12, 0.0f);
                float f13 = 1.5f * ((f6 * f10) - f11);
                canvas2.rotate(f13);
                int i5 = i3;
                canvas2.translate(0.0f, ((float) Math.pow(d2, 0.800000011920929d)) * (-ul.M(200.0f)));
                canvas2.translate(ul.M(5.0f) * sin * ((float) Math.pow(d2, 0.5d)), 0.0f);
                canvas2.rotate(((float) (Math.sin((Math.pow(d2, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d2, 0.20000000298023224d)))) * (-6.0f));
                float T13 = ul.T1(0.4f, f11, T12);
                canvas2.scale(T13, T13);
                canvas2.translate((-M2) / f10, (-M3) / f10);
                float f14 = M3 / f10;
                canvas2.drawRoundRect(0.0f, 0.0f, M2, M3, f14, f14, paint);
                imageReceiver.h(canvas2, null);
                Canvas canvas3 = canvas2;
                m18Var.g.c(ul.M(18.0f), f14, T12, -1, canvas3);
                canvas2 = canvas3;
                canvas2.restore();
                if (d99Var2 != null) {
                    canvas2.save();
                    canvas2.translate(ul.M(4.0f) * f12, 0.0f);
                    canvas2.rotate(f13);
                    canvas2.translate(0.0f, (-ul.M(200.0f)) * ((float) Math.pow(d2, 0.800000011920929d)));
                    canvas2.translate(sin * ul.M(5.0f) * ((float) Math.pow(d2, 0.5d)), 0.0f);
                    int M4 = ul.M(f8);
                    int i6 = (-M4) / 2;
                    int i7 = M4 / 2;
                    d99Var2.setBounds(i6, ul.M(8.0f) + i6, i7, ul.M(8.0f) + i7);
                    d99Var2.draw(canvas2);
                    canvas2.restore();
                }
                if (e < 1.0f && d < 1.0f) {
                    i = i5;
                } else {
                    ((m18) arrayList2.get(i5)).f.K();
                    arrayList2.remove(i5);
                    i = i5 - 1;
                }
                i3 = i + 1;
                n18Var = this;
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
