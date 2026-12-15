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
public final class o38 extends View {
    public final int a;
    public final RectF b;
    public final io c;
    public final m38 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public o38(Context context, int i) {
        super(context);
        this.b = new RectF();
        f73 f73Var = f73.f;
        io ioVar = new io(false, false, false);
        this.c = ioVar;
        this.e = new ArrayList();
        this.f = new int[]{2131624217, 2131624218, 2131624219, 2131624220, 2131624221};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        ioVar.setCallback(this);
        ioVar.r(false, true);
        ioVar.w(bm.M(40.0f));
        ioVar.x(bm.q1("fonts/num.otf"));
        ioVar.s(bm.M(12.0f), bm.M(3.5f), 0);
        ioVar.N = bm.q.x;
        ioVar.u(-1);
        ioVar.b = 17;
        this.d = new m38(this, (byte) 0);
    }

    public final void a(float f, m38 m38Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new tf6(this, (byte) 8));
        this.r.addListener(new mo4(this, f, m38Var, (byte) 2));
        this.r.setInterpolator(f73.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        bm.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new m38(this, (byte) 1));
    }

    public final void c(p38 p38Var) {
        this.b.set(p38Var.getX() - getX(), p38Var.getY() - getY(), (p38Var.getX() - getX()) + p38Var.getWidth(), (p38Var.getY() - getY()) + p38Var.getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        o38 o38Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float U1 = bm.U1(1.0f, 1.8f, o38Var.n);
        float f4 = 90.0f;
        int M = (int) (bm.M(90.0f) * U1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = o38Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = o38Var.b;
            if (i2 >= size) {
                break;
            }
            eb9 eb9Var = (eb9) arrayList.get(i2);
            if (eb9Var.b0 >= eb9Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                eb9Var.setBounds((int) (((bm.M(15.0f) * U1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) zu2.f(bm.M(15.0f), U1, rectF.left, f5), (int) (rectF.centerY() + f5));
                eb9Var.setAlpha((int) (o38Var.n * 255.0f));
                eb9Var.draw(canvas2);
            }
            i2++;
        }
        canvas2.save();
        canvas2.translate(rectF.centerX(), rectF.top - bm.M(1.0f));
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = o38Var.h;
            if (i3 < arrayList2.size()) {
                n38 n38Var = (n38) arrayList2.get(i3);
                float f6 = n38Var.c;
                float f7 = n38Var.b;
                ImageReceiver imageReceiver = n38Var.f;
                float e = n38Var.i.e(z, f3);
                float d = n38Var.j.d(n38Var.h);
                float f8 = f4;
                float M2 = bm.M(23.0f) + n38Var.g.c;
                float M3 = bm.M(18.0f);
                float f9 = f;
                float f10 = f2;
                float f11 = f3;
                float U12 = bm.U1(0.0f, bm.U1(f3, 0.0f, d), Utilities.l(Math.min(bm.A1(e, f3, 0.85f), bm.A1(e, 0.0f, 0.12f))));
                Paint paint = n38Var.e;
                int i4 = (int) (U12 * f9);
                paint.setAlpha(i4);
                eb9 eb9Var2 = n38Var.d;
                if (eb9Var2 != null) {
                    eb9Var2.setAlpha(i4);
                }
                imageReceiver.setAlpha(U12);
                canvas2.save();
                double d2 = e;
                float sin = (float) Math.sin(Math.pow(d2, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
                float f12 = (f7 * f10) - f11;
                canvas2.translate(bm.M(4.0f) * f12, 0.0f);
                float f13 = 1.5f * ((f6 * f10) - f11);
                canvas2.rotate(f13);
                int i5 = i3;
                canvas2.translate(0.0f, ((float) Math.pow(d2, 0.800000011920929d)) * (-bm.M(200.0f)));
                canvas2.translate(bm.M(5.0f) * sin * ((float) Math.pow(d2, 0.5d)), 0.0f);
                canvas2.rotate(((float) (Math.sin((Math.pow(d2, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d2, 0.20000000298023224d)))) * (-6.0f));
                float U13 = bm.U1(0.4f, f11, U12);
                canvas2.scale(U13, U13);
                canvas2.translate((-M2) / f10, (-M3) / f10);
                float f14 = M3 / f10;
                canvas2.drawRoundRect(0.0f, 0.0f, M2, M3, f14, f14, paint);
                imageReceiver.h(canvas2, null);
                Canvas canvas3 = canvas2;
                n38Var.g.c(bm.M(18.0f), f14, U12, -1, canvas3);
                canvas2 = canvas3;
                canvas2.restore();
                if (eb9Var2 != null) {
                    canvas2.save();
                    canvas2.translate(bm.M(4.0f) * f12, 0.0f);
                    canvas2.rotate(f13);
                    canvas2.translate(0.0f, (-bm.M(200.0f)) * ((float) Math.pow(d2, 0.800000011920929d)));
                    canvas2.translate(sin * bm.M(5.0f) * ((float) Math.pow(d2, 0.5d)), 0.0f);
                    int M4 = bm.M(f8);
                    int i6 = (-M4) / 2;
                    int i7 = M4 / 2;
                    eb9Var2.setBounds(i6, bm.M(8.0f) + i6, i7, bm.M(8.0f) + i7);
                    eb9Var2.draw(canvas2);
                    canvas2.restore();
                }
                if (e < 1.0f && d < 1.0f) {
                    i = i5;
                } else {
                    ((n38) arrayList2.get(i5)).f.K();
                    arrayList2.remove(i5);
                    i = i5 - 1;
                }
                i3 = i + 1;
                o38Var = this;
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
