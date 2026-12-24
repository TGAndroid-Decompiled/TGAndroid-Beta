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
public final class sb8 extends View {
    public final int a;
    public final RectF b;
    public final jp c;
    public final qb8 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public sb8(Context context, int i) {
        super(context);
        this.b = new RectF();
        m93 m93Var = m93.f;
        jp jpVar = new jp(false, false, false);
        this.c = jpVar;
        this.e = new ArrayList();
        this.f = new int[]{2131624231, 2131624232, 2131624233, 2131624234, 2131624235};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        jpVar.setCallback(this);
        jpVar.r(false, true);
        jpVar.w(cn.M(40.0f));
        jpVar.x(cn.r1("fonts/num.otf"));
        jpVar.s(cn.M(12.0f), cn.M(3.5f), 0);
        jpVar.N = cn.q.x;
        jpVar.u(-1);
        jpVar.b = 17;
        this.d = new qb8(this, (byte) 0);
    }

    public final void a(float f, qb8 qb8Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new bm6(this, (byte) 10));
        this.r.addListener(new kt4(this, f, qb8Var, (byte) 2));
        this.r.setInterpolator(m93.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        cn.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new qb8(this, (byte) 1));
    }

    public final void c(tb8 tb8Var) {
        this.b.set(tb8Var.getX() - getX(), tb8Var.getY() - getY(), (tb8Var.getX() - getX()) + tb8Var.getWidth(), (tb8Var.getY() - getY()) + tb8Var.getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        sb8 sb8Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float V1 = cn.V1(1.0f, 1.8f, sb8Var.n);
        float f4 = 90.0f;
        int M = (int) (cn.M(90.0f) * V1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = sb8Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = sb8Var.b;
            if (i2 >= size) {
                break;
            }
            vj9 vj9Var = (vj9) arrayList.get(i2);
            if (vj9Var.e0 >= vj9Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                vj9Var.setBounds((int) (((cn.M(15.0f) * V1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) ax2.i(cn.M(15.0f), V1, rectF.left, f5), (int) (rectF.centerY() + f5));
                vj9Var.setAlpha((int) (sb8Var.n * 255.0f));
                vj9Var.draw(canvas2);
            }
            i2++;
        }
        canvas2.save();
        canvas2.translate(rectF.centerX(), rectF.top - cn.M(1.0f));
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = sb8Var.h;
            if (i3 < arrayList2.size()) {
                rb8 rb8Var = (rb8) arrayList2.get(i3);
                float f6 = rb8Var.c;
                float f7 = rb8Var.b;
                ImageReceiver imageReceiver = rb8Var.f;
                float f8 = rb8Var.i.f(z, f3);
                float e = rb8Var.j.e(rb8Var.h);
                float f9 = f4;
                float M2 = cn.M(23.0f) + rb8Var.g.c;
                float M3 = cn.M(18.0f);
                float f10 = f;
                float f11 = f2;
                float f12 = f3;
                float V12 = cn.V1(0.0f, cn.V1(f3, 0.0f, e), Utilities.l(Math.min(cn.B1(f8, f3, 0.85f), cn.B1(f8, 0.0f, 0.12f))));
                Paint paint = rb8Var.e;
                int i4 = (int) (V12 * f10);
                paint.setAlpha(i4);
                vj9 vj9Var2 = rb8Var.d;
                if (vj9Var2 != null) {
                    vj9Var2.setAlpha(i4);
                }
                imageReceiver.setAlpha(V12);
                canvas2.save();
                double d = f8;
                float sin = (float) Math.sin(Math.pow(d, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
                float f13 = (f7 * f11) - f12;
                canvas2.translate(cn.M(4.0f) * f13, 0.0f);
                float f14 = 1.5f * ((f6 * f11) - f12);
                canvas2.rotate(f14);
                int i5 = i3;
                canvas2.translate(0.0f, ((float) Math.pow(d, 0.800000011920929d)) * (-cn.M(200.0f)));
                canvas2.translate(cn.M(5.0f) * sin * ((float) Math.pow(d, 0.5d)), 0.0f);
                canvas2.rotate(((float) (Math.sin((Math.pow(d, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d, 0.20000000298023224d)))) * (-6.0f));
                float V13 = cn.V1(0.4f, f12, V12);
                canvas2.scale(V13, V13);
                canvas2.translate((-M2) / f11, (-M3) / f11);
                float f15 = M3 / f11;
                canvas2.drawRoundRect(0.0f, 0.0f, M2, M3, f15, f15, paint);
                imageReceiver.g(canvas2);
                Canvas canvas3 = canvas2;
                rb8Var.g.c(cn.M(18.0f), f15, V12, -1, canvas3);
                canvas2 = canvas3;
                canvas2.restore();
                if (vj9Var2 != null) {
                    canvas2.save();
                    canvas2.translate(cn.M(4.0f) * f13, 0.0f);
                    canvas2.rotate(f14);
                    canvas2.translate(0.0f, (-cn.M(200.0f)) * ((float) Math.pow(d, 0.800000011920929d)));
                    canvas2.translate(sin * cn.M(5.0f) * ((float) Math.pow(d, 0.5d)), 0.0f);
                    int M4 = cn.M(f9);
                    int i6 = (-M4) / 2;
                    int i7 = M4 / 2;
                    vj9Var2.setBounds(i6, cn.M(8.0f) + i6, i7, cn.M(8.0f) + i7);
                    vj9Var2.draw(canvas2);
                    canvas2.restore();
                }
                if (f8 < 1.0f && e < 1.0f) {
                    i = i5;
                } else {
                    ((rb8) arrayList2.get(i5)).f.J();
                    arrayList2.remove(i5);
                    i = i5 - 1;
                }
                i3 = i + 1;
                sb8Var = this;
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
