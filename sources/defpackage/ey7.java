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
public final class ey7 extends View {
    public final int a;
    public final RectF b;
    public final hn c;
    public final cy7 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public ey7(Context context, int i) {
        super(context);
        this.b = new RectF();
        v43 v43Var = v43.f;
        hn hnVar = new hn(false, false, false);
        this.c = hnVar;
        this.e = new ArrayList();
        this.f = new int[]{2131624216, 2131624217, 2131624218, 2131624219, 2131624220};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        hnVar.setCallback(this);
        hnVar.r(false, true);
        hnVar.w(hl.M(40.0f));
        hnVar.x(hl.o1("fonts/num.otf"));
        hnVar.s(hl.M(12.0f), hl.M(3.5f), 0);
        hnVar.N = hl.q.x;
        hnVar.u(-1);
        hnVar.b = 17;
        this.d = new cy7(this, (byte) 0);
    }

    public final void a(float f, cy7 cy7Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new gi4(this, (byte) 28));
        this.r.addListener(new pl4(this, f, cy7Var, (byte) 2));
        this.r.setInterpolator(v43.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        hl.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new cy7(this, (byte) 1));
    }

    public final void c(fy7 fy7Var) {
        this.b.set(fy7Var.getX() - getX(), fy7Var.getY() - getY(), (fy7Var.getX() - getX()) + fy7Var.getWidth(), (fy7Var.getY() - getY()) + fy7Var.getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        ey7 ey7Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float S1 = hl.S1(1.0f, 1.8f, ey7Var.n);
        float f4 = 90.0f;
        int M = (int) (hl.M(90.0f) * S1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = ey7Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = ey7Var.b;
            if (i2 >= size) {
                break;
            }
            p59 p59Var = (p59) arrayList.get(i2);
            if (p59Var.b0 >= p59Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                p59Var.setBounds((int) (((hl.M(15.0f) * S1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) ls2.i(hl.M(15.0f), S1, rectF.left, f5), (int) (rectF.centerY() + f5));
                p59Var.setAlpha((int) (ey7Var.n * 255.0f));
                p59Var.draw(canvas2);
            }
            i2++;
        }
        canvas2.save();
        canvas2.translate(rectF.centerX(), rectF.top - hl.M(1.0f));
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = ey7Var.h;
            if (i3 < arrayList2.size()) {
                dy7 dy7Var = (dy7) arrayList2.get(i3);
                float f6 = dy7Var.c;
                float f7 = dy7Var.b;
                ImageReceiver imageReceiver = dy7Var.f;
                float e = dy7Var.i.e(z, f3);
                float d = dy7Var.j.d(dy7Var.h);
                float f8 = f4;
                float M2 = hl.M(23.0f) + dy7Var.g.c;
                float M3 = hl.M(18.0f);
                float f9 = f;
                float f10 = f2;
                float f11 = f3;
                float S12 = hl.S1(0.0f, hl.S1(f3, 0.0f, d), Utilities.l(Math.min(hl.y1(e, f3, 0.85f), hl.y1(e, 0.0f, 0.12f))));
                Paint paint = dy7Var.e;
                int i4 = (int) (S12 * f9);
                paint.setAlpha(i4);
                p59 p59Var2 = dy7Var.d;
                if (p59Var2 != null) {
                    p59Var2.setAlpha(i4);
                }
                imageReceiver.setAlpha(S12);
                canvas2.save();
                double d2 = e;
                float sin = (float) Math.sin(Math.pow(d2, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
                float f12 = (f7 * f10) - f11;
                canvas2.translate(hl.M(4.0f) * f12, 0.0f);
                float f13 = 1.5f * ((f6 * f10) - f11);
                canvas2.rotate(f13);
                int i5 = i3;
                canvas2.translate(0.0f, ((float) Math.pow(d2, 0.800000011920929d)) * (-hl.M(200.0f)));
                canvas2.translate(hl.M(5.0f) * sin * ((float) Math.pow(d2, 0.5d)), 0.0f);
                canvas2.rotate(((float) (Math.sin((Math.pow(d2, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d2, 0.20000000298023224d)))) * (-6.0f));
                float S13 = hl.S1(0.4f, f11, S12);
                canvas2.scale(S13, S13);
                canvas2.translate((-M2) / f10, (-M3) / f10);
                float f14 = M3 / f10;
                canvas2.drawRoundRect(0.0f, 0.0f, M2, M3, f14, f14, paint);
                imageReceiver.h(canvas2, null);
                Canvas canvas3 = canvas2;
                dy7Var.g.c(hl.M(18.0f), f14, S12, -1, canvas3);
                canvas2 = canvas3;
                canvas2.restore();
                if (p59Var2 != null) {
                    canvas2.save();
                    canvas2.translate(hl.M(4.0f) * f12, 0.0f);
                    canvas2.rotate(f13);
                    canvas2.translate(0.0f, (-hl.M(200.0f)) * ((float) Math.pow(d2, 0.800000011920929d)));
                    canvas2.translate(sin * hl.M(5.0f) * ((float) Math.pow(d2, 0.5d)), 0.0f);
                    int M4 = hl.M(f8);
                    int i6 = (-M4) / 2;
                    int i7 = M4 / 2;
                    p59Var2.setBounds(i6, hl.M(8.0f) + i6, i7, hl.M(8.0f) + i7);
                    p59Var2.draw(canvas2);
                    canvas2.restore();
                }
                if (e < 1.0f && d < 1.0f) {
                    i = i5;
                } else {
                    ((dy7) arrayList2.get(i5)).f.K();
                    arrayList2.remove(i5);
                    i = i5 - 1;
                }
                i3 = i + 1;
                ey7Var = this;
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
