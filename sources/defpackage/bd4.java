package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class bd4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public bd4(View view) {
        this.h = new Paint(1);
        this.d = new mm(350L, view, v43.h);
        this.f = new c59(view);
        this.g = new w41(view);
        hn hnVar = new hn(false, false, false);
        this.e = hnVar;
        hnVar.w(hl.M(11.0f));
        hnVar.r(true, true);
        hnVar.setCallback(view);
        hnVar.N = (int) (hl.q.x * 0.3f);
        this.b = false;
        hnVar.t(xd6.M0(2131746158, null), false, true);
        String M0 = xd6.M0(2131746157, null);
        TextPaint textPaint = hnVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(xd6.M0(2131746158, null))));
    }

    public final void a(jc4 jc4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == jc4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (jc4Var.W0 > ((jc4) arrayList.get(i)).W0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, jc4Var);
        } else {
            arrayList.add(jc4Var);
        }
    }

    public final void b(boolean z) {
        gp3 gp3Var = (gp3) this.f;
        ad4 ad4Var = (ad4) this.h;
        if (z) {
            gp3Var.a(ad4Var);
            ad4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            gp3Var.a(ad4Var);
            gp3Var.d(ad4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        c59 c59Var = (c59) this.f;
        hn hnVar = (hn) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746157;
            } else {
                i2 = 2131746158;
            }
            hnVar.t(xd6.M0(i2, null), true, true);
        }
        float c = hnVar.c();
        float M = hl.M(17.66f);
        rectF.set(f - ((int) (c + hl.M(23.66f))), f2 - M, f, f2);
        float a = ((w41) this.g).a(0.02f) * ((mm) this.d).d(z2);
        if (a > 0.0f) {
            paint.setColor(fn2.o(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            hnVar.setBounds((int) (rectF.left + hl.M(6.0f)), (int) rectF.top, (int) (rectF.right - hl.M(17.66f)), (int) rectF.bottom);
            hnVar.u(i);
            hnVar.draw(canvas);
            float M2 = hl.M(14.0f);
            float f4 = M2 / 2.0f;
            c59Var.setBounds((int) ((rectF.right - hl.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + hl.M(0.33f)), (int) (rectF.right - hl.M(3.33f)), (int) (rectF.centerY() + f4 + hl.M(0.33f)));
            Paint paint2 = c59Var.b;
            paint2.setColor(i);
            paint2.setAlpha(c59Var.d);
            boolean z3 = !z;
            if (c59Var.e != z3) {
                c59Var.e = z3;
                c59Var.a.invalidate();
            }
            c59Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((w41) this.g).c(z);
    }

    public bd4(int i, int i2, gp3 gp3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new ad4(this, (byte) 0);
        this.h = new ad4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = gp3Var;
    }
}
