package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class jk4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public jk4(View view) {
        this.h = new Paint(1);
        this.d = new go(350L, view, d93.h);
        this.f = new dj9(view);
        this.g = new p71(view);
        hp hpVar = new hp(false, false, false);
        this.e = hpVar;
        hpVar.w(an.M(11.0f));
        hpVar.r(true, true);
        hpVar.setCallback(view);
        hpVar.N = (int) (an.q.x * 0.3f);
        this.b = false;
        hpVar.t(qo6.M0(2131746003, null), false, true);
        String M0 = qo6.M0(2131746002, null);
        TextPaint textPaint = hpVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(qo6.M0(2131746003, null))));
    }

    public final void a(rj4 rj4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == rj4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (rj4Var.X0 > ((rj4) arrayList.get(i)).X0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, rj4Var);
        } else {
            arrayList.add(rj4Var);
        }
    }

    public final void b(boolean z) {
        jv3 jv3Var = (jv3) this.f;
        ik4 ik4Var = (ik4) this.h;
        if (z) {
            jv3Var.a(ik4Var);
            ik4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            jv3Var.a(ik4Var);
            jv3Var.c(ik4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        dj9 dj9Var = (dj9) this.f;
        hp hpVar = (hp) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746002;
            } else {
                i2 = 2131746003;
            }
            hpVar.t(qo6.M0(i2, null), true, true);
        }
        float c = hpVar.c();
        float M = an.M(17.66f);
        rectF.set(f - ((int) (c + an.M(23.66f))), f2 - M, f, f2);
        float a = ((p71) this.g).a(0.02f) * ((go) this.d).e(z2);
        if (a > 0.0f) {
            paint.setColor(gr2.p(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            hpVar.setBounds((int) (rectF.left + an.M(6.0f)), (int) rectF.top, (int) (rectF.right - an.M(17.66f)), (int) rectF.bottom);
            hpVar.u(i);
            hpVar.draw(canvas);
            float M2 = an.M(14.0f);
            float f4 = M2 / 2.0f;
            dj9Var.setBounds((int) ((rectF.right - an.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + an.M(0.33f)), (int) (rectF.right - an.M(3.33f)), (int) (rectF.centerY() + f4 + an.M(0.33f)));
            Paint paint2 = dj9Var.b;
            paint2.setColor(i);
            paint2.setAlpha(dj9Var.d);
            boolean z3 = !z;
            if (dj9Var.e != z3) {
                dj9Var.e = z3;
                dj9Var.a.invalidate();
            }
            dj9Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((p71) this.g).c(z);
    }

    public jk4(int i, int i2, jv3 jv3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new ik4(this, (byte) 0);
        this.h = new ik4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = jv3Var;
    }
}
