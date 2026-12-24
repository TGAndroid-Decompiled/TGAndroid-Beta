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
public final class f58 extends View {
    public final int a;
    public final RectF b;
    public final io c;
    public final d58 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public f58(Context context, int i) {
        super(context);
        this.b = new RectF();
        a73 a73Var = a73.f;
        io ioVar = new io(false, false, false);
        this.c = ioVar;
        this.e = new ArrayList();
        this.f = new int[]{2131624218, 2131624219, 2131624220, 2131624221, 2131624222};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        ioVar.setCallback(this);
        ioVar.r(false, true);
        ioVar.w(bm.M(40.0f));
        ioVar.x(bm.r1("fonts/num.otf"));
        ioVar.s(bm.M(12.0f), bm.M(3.5f), 0);
        ioVar.N = bm.q.x;
        ioVar.u(-1);
        ioVar.b = 17;
        this.d = new d58(this, (byte) 0);
    }

    public final void a(float f, d58 d58Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new hg6(this, (byte) 8));
        this.r.addListener(new ko4(this, f, d58Var, (byte) 2));
        this.r.setInterpolator(a73.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        bm.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new d58(this, (byte) 1));
    }

    public final void c(g58 g58Var) {
        this.b.set(g58Var.getX() - getX(), g58Var.getY() - getY(), (g58Var.getX() - getX()) + g58Var.getWidth(), (g58Var.getY() - getY()) + g58Var.getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        f58 f58Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float V1 = bm.V1(1.0f, 1.8f, f58Var.n);
        float f4 = 90.0f;
        int M = (int) (bm.M(90.0f) * V1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = f58Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = f58Var.b;
            if (i2 >= size) {
                break;
            }
            cd9 cd9Var = (cd9) arrayList.get(i2);
            if (cd9Var.b0 >= cd9Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                cd9Var.setBounds((int) (((bm.M(15.0f) * V1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) xu2.f(bm.M(15.0f), V1, rectF.left, f5), (int) (rectF.centerY() + f5));
                cd9Var.setAlpha((int) (f58Var.n * 255.0f));
                cd9Var.draw(canvas2);
            }
            i2++;
        }
        canvas2.save();
        canvas2.translate(rectF.centerX(), rectF.top - bm.M(1.0f));
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = f58Var.h;
            if (i3 < arrayList2.size()) {
                e58 e58Var = (e58) arrayList2.get(i3);
                float f6 = e58Var.c;
                float f7 = e58Var.b;
                ImageReceiver imageReceiver = e58Var.f;
                float f8 = e58Var.i.f(z, f3);
                float e = e58Var.j.e(e58Var.h);
                float f9 = f4;
                float M2 = bm.M(23.0f) + e58Var.g.c;
                float M3 = bm.M(18.0f);
                float f10 = f;
                float f11 = f2;
                float f12 = f3;
                float V12 = bm.V1(0.0f, bm.V1(f3, 0.0f, e), Utilities.l(Math.min(bm.B1(f8, f3, 0.85f), bm.B1(f8, 0.0f, 0.12f))));
                Paint paint = e58Var.e;
                int i4 = (int) (V12 * f10);
                paint.setAlpha(i4);
                cd9 cd9Var2 = e58Var.d;
                if (cd9Var2 != null) {
                    cd9Var2.setAlpha(i4);
                }
                imageReceiver.setAlpha(V12);
                canvas2.save();
                double d = f8;
                float sin = (float) Math.sin(Math.pow(d, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
                float f13 = (f7 * f11) - f12;
                canvas2.translate(bm.M(4.0f) * f13, 0.0f);
                float f14 = 1.5f * ((f6 * f11) - f12);
                canvas2.rotate(f14);
                int i5 = i3;
                canvas2.translate(0.0f, ((float) Math.pow(d, 0.800000011920929d)) * (-bm.M(200.0f)));
                canvas2.translate(bm.M(5.0f) * sin * ((float) Math.pow(d, 0.5d)), 0.0f);
                canvas2.rotate(((float) (Math.sin((Math.pow(d, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d, 0.20000000298023224d)))) * (-6.0f));
                float V13 = bm.V1(0.4f, f12, V12);
                canvas2.scale(V13, V13);
                canvas2.translate((-M2) / f11, (-M3) / f11);
                float f15 = M3 / f11;
                canvas2.drawRoundRect(0.0f, 0.0f, M2, M3, f15, f15, paint);
                imageReceiver.g(canvas2);
                Canvas canvas3 = canvas2;
                e58Var.g.c(bm.M(18.0f), f15, V12, -1, canvas3);
                canvas2 = canvas3;
                canvas2.restore();
                if (cd9Var2 != null) {
                    canvas2.save();
                    canvas2.translate(bm.M(4.0f) * f13, 0.0f);
                    canvas2.rotate(f14);
                    canvas2.translate(0.0f, (-bm.M(200.0f)) * ((float) Math.pow(d, 0.800000011920929d)));
                    canvas2.translate(sin * bm.M(5.0f) * ((float) Math.pow(d, 0.5d)), 0.0f);
                    int M4 = bm.M(f9);
                    int i6 = (-M4) / 2;
                    int i7 = M4 / 2;
                    cd9Var2.setBounds(i6, bm.M(8.0f) + i6, i7, bm.M(8.0f) + i7);
                    cd9Var2.draw(canvas2);
                    canvas2.restore();
                }
                if (f8 < 1.0f && e < 1.0f) {
                    i = i5;
                } else {
                    ((e58) arrayList2.get(i5)).f.J();
                    arrayList2.remove(i5);
                    i = i5 - 1;
                }
                i3 = i + 1;
                f58Var = this;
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
