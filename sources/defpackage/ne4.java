package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class ne4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ne4(View view) {
        this.h = new Paint(1);
        this.d = new un(350L, view, t43.h);
        this.f = new n69(view);
        this.g = new a61(view);
        wo woVar = new wo(false, false, false);
        this.e = woVar;
        woVar.w(pm.M(11.0f));
        woVar.r(true, true);
        woVar.setCallback(view);
        woVar.N = (int) (pm.q.x * 0.3f);
        this.b = false;
        woVar.t(rf6.M0(2131745970, null), false, true);
        String M0 = rf6.M0(2131745969, null);
        TextPaint textPaint = woVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(rf6.M0(2131745970, null))));
    }

    public final void a(wd4 wd4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == wd4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (wd4Var.T0 > ((wd4) arrayList.get(i)).T0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, wd4Var);
        } else {
            arrayList.add(wd4Var);
        }
    }

    public final void b(boolean z) {
        tq3 tq3Var = (tq3) this.f;
        me4 me4Var = (me4) this.h;
        if (z) {
            tq3Var.a(me4Var);
            me4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            tq3Var.a(me4Var);
            tq3Var.c(me4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        n69 n69Var = (n69) this.f;
        wo woVar = (wo) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131745969;
            } else {
                i2 = 2131745970;
            }
            woVar.t(rf6.M0(i2, null), true, true);
        }
        float c = woVar.c();
        float M = pm.M(17.66f);
        rectF.set(f - ((int) (c + pm.M(23.66f))), f2 - M, f, f2);
        float a = ((a61) this.g).a(0.02f) * ((un) this.d).e(z2);
        if (a > 0.0f) {
            paint.setColor(en2.p(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            woVar.setBounds((int) (rectF.left + pm.M(6.0f)), (int) rectF.top, (int) (rectF.right - pm.M(17.66f)), (int) rectF.bottom);
            woVar.u(i);
            woVar.draw(canvas);
            float M2 = pm.M(14.0f);
            float f4 = M2 / 2.0f;
            n69Var.setBounds((int) ((rectF.right - pm.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + pm.M(0.33f)), (int) (rectF.right - pm.M(3.33f)), (int) (rectF.centerY() + f4 + pm.M(0.33f)));
            Paint paint2 = n69Var.b;
            paint2.setColor(i);
            paint2.setAlpha(n69Var.d);
            boolean z3 = !z;
            if (n69Var.e != z3) {
                n69Var.e = z3;
                n69Var.a.invalidate();
            }
            n69Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((a61) this.g).c(z);
    }

    public ne4(int i, int i2, tq3 tq3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new me4(this, (byte) 0);
        this.h = new me4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = tq3Var;
    }
}
