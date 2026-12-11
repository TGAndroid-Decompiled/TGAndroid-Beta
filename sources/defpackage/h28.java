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
public final class h28 extends View {
    public final int a;
    public final RectF b;
    public final ho c;
    public final f28 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public h28(Context context, int i) {
        super(context);
        this.b = new RectF();
        r63 r63Var = r63.f;
        ho hoVar = new ho(false, false, false);
        this.c = hoVar;
        this.e = new ArrayList();
        this.f = new int[]{2131624217, 2131624218, 2131624219, 2131624220, 2131624221};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        hoVar.setCallback(this);
        hoVar.r(false, true);
        hoVar.w(am.M(40.0f));
        hoVar.x(am.q1("fonts/num.otf"));
        hoVar.s(am.M(12.0f), am.M(3.5f), 0);
        hoVar.N = am.q.x;
        hoVar.u(-1);
        hoVar.b = 17;
        this.d = new f28(this, (byte) 0);
    }

    public final void a(float f, f28 f28Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new ue6(this, (byte) 7));
        this.r.addListener(new vn4(this, f, f28Var, (byte) 2));
        this.r.setInterpolator(r63.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        am.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new f28(this, (byte) 1));
    }

    public final void c(i28 i28Var) {
        this.b.set(i28Var.getX() - getX(), i28Var.getY() - getY(), (i28Var.getX() - getX()) + i28Var.getWidth(), (i28Var.getY() - getY()) + i28Var.getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        h28 h28Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float U1 = am.U1(1.0f, 1.8f, h28Var.n);
        float f4 = 90.0f;
        int M = (int) (am.M(90.0f) * U1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = h28Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = h28Var.b;
            if (i2 >= size) {
                break;
            }
            z99 z99Var = (z99) arrayList.get(i2);
            if (z99Var.b0 >= z99Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                z99Var.setBounds((int) (((am.M(15.0f) * U1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) ku2.g(am.M(15.0f), U1, rectF.left, f5), (int) (rectF.centerY() + f5));
                z99Var.setAlpha((int) (h28Var.n * 255.0f));
                z99Var.draw(canvas2);
            }
            i2++;
        }
        canvas2.save();
        canvas2.translate(rectF.centerX(), rectF.top - am.M(1.0f));
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = h28Var.h;
            if (i3 < arrayList2.size()) {
                g28 g28Var = (g28) arrayList2.get(i3);
                float f6 = g28Var.c;
                float f7 = g28Var.b;
                ImageReceiver imageReceiver = g28Var.f;
                float e = g28Var.i.e(z, f3);
                float d = g28Var.j.d(g28Var.h);
                float f8 = f4;
                float M2 = am.M(23.0f) + g28Var.g.c;
                float M3 = am.M(18.0f);
                float f9 = f;
                float f10 = f2;
                float f11 = f3;
                float U12 = am.U1(0.0f, am.U1(f3, 0.0f, d), Utilities.l(Math.min(am.A1(e, f3, 0.85f), am.A1(e, 0.0f, 0.12f))));
                Paint paint = g28Var.e;
                int i4 = (int) (U12 * f9);
                paint.setAlpha(i4);
                z99 z99Var2 = g28Var.d;
                if (z99Var2 != null) {
                    z99Var2.setAlpha(i4);
                }
                imageReceiver.setAlpha(U12);
                canvas2.save();
                double d2 = e;
                float sin = (float) Math.sin(Math.pow(d2, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
                float f12 = (f7 * f10) - f11;
                canvas2.translate(am.M(4.0f) * f12, 0.0f);
                float f13 = 1.5f * ((f6 * f10) - f11);
                canvas2.rotate(f13);
                int i5 = i3;
                canvas2.translate(0.0f, ((float) Math.pow(d2, 0.800000011920929d)) * (-am.M(200.0f)));
                canvas2.translate(am.M(5.0f) * sin * ((float) Math.pow(d2, 0.5d)), 0.0f);
                canvas2.rotate(((float) (Math.sin((Math.pow(d2, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d2, 0.20000000298023224d)))) * (-6.0f));
                float U13 = am.U1(0.4f, f11, U12);
                canvas2.scale(U13, U13);
                canvas2.translate((-M2) / f10, (-M3) / f10);
                float f14 = M3 / f10;
                canvas2.drawRoundRect(0.0f, 0.0f, M2, M3, f14, f14, paint);
                imageReceiver.h(canvas2, null);
                Canvas canvas3 = canvas2;
                g28Var.g.c(am.M(18.0f), f14, U12, -1, canvas3);
                canvas2 = canvas3;
                canvas2.restore();
                if (z99Var2 != null) {
                    canvas2.save();
                    canvas2.translate(am.M(4.0f) * f12, 0.0f);
                    canvas2.rotate(f13);
                    canvas2.translate(0.0f, (-am.M(200.0f)) * ((float) Math.pow(d2, 0.800000011920929d)));
                    canvas2.translate(sin * am.M(5.0f) * ((float) Math.pow(d2, 0.5d)), 0.0f);
                    int M4 = am.M(f8);
                    int i6 = (-M4) / 2;
                    int i7 = M4 / 2;
                    z99Var2.setBounds(i6, am.M(8.0f) + i6, i7, am.M(8.0f) + i7);
                    z99Var2.draw(canvas2);
                    canvas2.restore();
                }
                if (e < 1.0f && d < 1.0f) {
                    i = i5;
                } else {
                    ((g28) arrayList2.get(i5)).f.K();
                    arrayList2.remove(i5);
                    i = i5 - 1;
                }
                i3 = i + 1;
                h28Var = this;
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
