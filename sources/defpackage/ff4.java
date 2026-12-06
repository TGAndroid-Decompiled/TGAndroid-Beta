package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class ff4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ff4(View view) {
        this.h = new Paint(1);
        this.d = new zm(350L, view, n63.h);
        this.f = new q89(view);
        this.g = new z51(view);
        zn znVar = new zn(false, false, false);
        this.e = znVar;
        znVar.w(ul.M(11.0f));
        znVar.r(true, true);
        znVar.setCallback(view);
        znVar.N = (int) (ul.q.x * 0.3f);
        this.b = false;
        znVar.t(fg6.M0(2131746114, null), false, true);
        String M0 = fg6.M0(2131746113, null);
        TextPaint textPaint = znVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(fg6.M0(2131746114, null))));
    }

    public final void a(ne4 ne4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == ne4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (ne4Var.W0 > ((ne4) arrayList.get(i)).W0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, ne4Var);
        } else {
            arrayList.add(ne4Var);
        }
    }

    public final void b(boolean z) {
        ar3 ar3Var = (ar3) this.f;
        ef4 ef4Var = (ef4) this.h;
        if (z) {
            ar3Var.a(ef4Var);
            ef4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            ar3Var.a(ef4Var);
            ar3Var.c(ef4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        q89 q89Var = (q89) this.f;
        zn znVar = (zn) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746113;
            } else {
                i2 = 2131746114;
            }
            znVar.t(fg6.M0(i2, null), true, true);
        }
        float c = znVar.c();
        float M = ul.M(17.66f);
        rectF.set(f - ((int) (c + ul.M(23.66f))), f2 - M, f, f2);
        float a = ((z51) this.g).a(0.02f) * ((zm) this.d).d(z2);
        if (a > 0.0f) {
            paint.setColor(qo2.o(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            znVar.setBounds((int) (rectF.left + ul.M(6.0f)), (int) rectF.top, (int) (rectF.right - ul.M(17.66f)), (int) rectF.bottom);
            znVar.u(i);
            znVar.draw(canvas);
            float M2 = ul.M(14.0f);
            float f4 = M2 / 2.0f;
            q89Var.setBounds((int) ((rectF.right - ul.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + ul.M(0.33f)), (int) (rectF.right - ul.M(3.33f)), (int) (rectF.centerY() + f4 + ul.M(0.33f)));
            Paint paint2 = q89Var.b;
            paint2.setColor(i);
            paint2.setAlpha(q89Var.d);
            boolean z3 = !z;
            if (q89Var.e != z3) {
                q89Var.e = z3;
                q89Var.a.invalidate();
            }
            q89Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((z51) this.g).c(z);
    }

    public ff4(int i, int i2, ar3 ar3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new ef4(this, (byte) 0);
        this.h = new ef4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = ar3Var;
    }
}
