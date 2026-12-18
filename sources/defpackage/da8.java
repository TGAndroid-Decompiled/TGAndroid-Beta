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
public final class da8 extends View {
    public final int a;
    public final RectF b;
    public final jo c;
    public final ba8 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public da8(Context context, int i) {
        super(context);
        this.b = new RectF();
        i83 i83Var = i83.f;
        jo joVar = new jo(false, false, false);
        this.c = joVar;
        this.e = new ArrayList();
        this.f = new int[]{2131624230, 2131624231, 2131624232, 2131624233, 2131624234};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        joVar.setCallback(this);
        joVar.r(false, true);
        joVar.w(cm.M(40.0f));
        joVar.x(cm.q1("fonts/num.otf"));
        joVar.s(cm.M(12.0f), cm.M(3.5f), 0);
        joVar.N = cm.q.x;
        joVar.u(-1);
        joVar.b = 17;
        this.d = new ba8(this, (byte) 0);
    }

    public final void a(float f, ba8 ba8Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new yk6(this, (byte) 9));
        this.r.addListener(new es4(this, f, ba8Var, (byte) 2));
        this.r.setInterpolator(i83.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        cm.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new ba8(this, (byte) 1));
    }

    public final void c(ea8 ea8Var) {
        this.b.set(ea8Var.getX() - getX(), ea8Var.getY() - getY(), (ea8Var.getX() - getX()) + ea8Var.getWidth(), (ea8Var.getY() - getY()) + ea8Var.getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        da8 da8Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float U1 = cm.U1(1.0f, 1.8f, da8Var.n);
        float f4 = 90.0f;
        int M = (int) (cm.M(90.0f) * U1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = da8Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = da8Var.b;
            if (i2 >= size) {
                break;
            }
            bi9 bi9Var = (bi9) arrayList.get(i2);
            if (bi9Var.e0 >= bi9Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                bi9Var.setBounds((int) (((cm.M(15.0f) * U1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) xv2.i(cm.M(15.0f), U1, rectF.left, f5), (int) (rectF.centerY() + f5));
                bi9Var.setAlpha((int) (da8Var.n * 255.0f));
                bi9Var.draw(canvas2);
            }
            i2++;
        }
        canvas2.save();
        canvas2.translate(rectF.centerX(), rectF.top - cm.M(1.0f));
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = da8Var.h;
            if (i3 < arrayList2.size()) {
                ca8 ca8Var = (ca8) arrayList2.get(i3);
                float f6 = ca8Var.c;
                float f7 = ca8Var.b;
                ImageReceiver imageReceiver = ca8Var.f;
                float e = ca8Var.i.e(z, f3);
                float d = ca8Var.j.d(ca8Var.h);
                float f8 = f4;
                float M2 = cm.M(23.0f) + ca8Var.g.c;
                float M3 = cm.M(18.0f);
                float f9 = f;
                float f10 = f2;
                float f11 = f3;
                float U12 = cm.U1(0.0f, cm.U1(f3, 0.0f, d), Utilities.l(Math.min(cm.A1(e, f3, 0.85f), cm.A1(e, 0.0f, 0.12f))));
                Paint paint = ca8Var.e;
                int i4 = (int) (U12 * f9);
                paint.setAlpha(i4);
                bi9 bi9Var2 = ca8Var.d;
                if (bi9Var2 != null) {
                    bi9Var2.setAlpha(i4);
                }
                imageReceiver.setAlpha(U12);
                canvas2.save();
                double d2 = e;
                float sin = (float) Math.sin(Math.pow(d2, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
                float f12 = (f7 * f10) - f11;
                canvas2.translate(cm.M(4.0f) * f12, 0.0f);
                float f13 = 1.5f * ((f6 * f10) - f11);
                canvas2.rotate(f13);
                int i5 = i3;
                canvas2.translate(0.0f, ((float) Math.pow(d2, 0.800000011920929d)) * (-cm.M(200.0f)));
                canvas2.translate(cm.M(5.0f) * sin * ((float) Math.pow(d2, 0.5d)), 0.0f);
                canvas2.rotate(((float) (Math.sin((Math.pow(d2, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d2, 0.20000000298023224d)))) * (-6.0f));
                float U13 = cm.U1(0.4f, f11, U12);
                canvas2.scale(U13, U13);
                canvas2.translate((-M2) / f10, (-M3) / f10);
                float f14 = M3 / f10;
                canvas2.drawRoundRect(0.0f, 0.0f, M2, M3, f14, f14, paint);
                imageReceiver.g(canvas2);
                Canvas canvas3 = canvas2;
                ca8Var.g.c(cm.M(18.0f), f14, U12, -1, canvas3);
                canvas2 = canvas3;
                canvas2.restore();
                if (bi9Var2 != null) {
                    canvas2.save();
                    canvas2.translate(cm.M(4.0f) * f12, 0.0f);
                    canvas2.rotate(f13);
                    canvas2.translate(0.0f, (-cm.M(200.0f)) * ((float) Math.pow(d2, 0.800000011920929d)));
                    canvas2.translate(sin * cm.M(5.0f) * ((float) Math.pow(d2, 0.5d)), 0.0f);
                    int M4 = cm.M(f8);
                    int i6 = (-M4) / 2;
                    int i7 = M4 / 2;
                    bi9Var2.setBounds(i6, cm.M(8.0f) + i6, i7, cm.M(8.0f) + i7);
                    bi9Var2.draw(canvas2);
                    canvas2.restore();
                }
                if (e < 1.0f && d < 1.0f) {
                    i = i5;
                } else {
                    ((ca8) arrayList2.get(i5)).f.J();
                    arrayList2.remove(i5);
                    i = i5 - 1;
                }
                i3 = i + 1;
                da8Var = this;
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
