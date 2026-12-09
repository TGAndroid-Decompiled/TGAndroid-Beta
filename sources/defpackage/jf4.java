package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class jf4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public jf4(View view) {
        this.h = new Paint(1);
        this.d = new gn(350L, view, t63.h);
        this.f = new v99(view);
        this.g = new e61(view);
        ho hoVar = new ho(false, false, false);
        this.e = hoVar;
        hoVar.w(bm.M(11.0f));
        hoVar.r(true, true);
        hoVar.setCallback(view);
        hoVar.N = (int) (bm.q.x * 0.3f);
        this.b = false;
        hoVar.t(kh6.M0(2131746105, null), false, true);
        String M0 = kh6.M0(2131746104, null);
        TextPaint textPaint = hoVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(kh6.M0(2131746105, null))));
    }

    public final void a(re4 re4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == re4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (re4Var.W0 > ((re4) arrayList.get(i)).W0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, re4Var);
        } else {
            arrayList.add(re4Var);
        }
    }

    public final void b(boolean z) {
        dr3 dr3Var = (dr3) this.f;
        if4 if4Var = (if4) this.h;
        if (z) {
            dr3Var.a(if4Var);
            if4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            dr3Var.a(if4Var);
            dr3Var.c(if4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        v99 v99Var = (v99) this.f;
        ho hoVar = (ho) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746104;
            } else {
                i2 = 2131746105;
            }
            hoVar.t(kh6.M0(i2, null), true, true);
        }
        float c = hoVar.c();
        float M = bm.M(17.66f);
        rectF.set(f - ((int) (c + bm.M(23.66f))), f2 - M, f, f2);
        float a = ((e61) this.g).a(0.02f) * ((gn) this.d).d(z2);
        if (a > 0.0f) {
            paint.setColor(vo2.o(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            hoVar.setBounds((int) (rectF.left + bm.M(6.0f)), (int) rectF.top, (int) (rectF.right - bm.M(17.66f)), (int) rectF.bottom);
            hoVar.u(i);
            hoVar.draw(canvas);
            float M2 = bm.M(14.0f);
            float f4 = M2 / 2.0f;
            v99Var.setBounds((int) ((rectF.right - bm.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + bm.M(0.33f)), (int) (rectF.right - bm.M(3.33f)), (int) (rectF.centerY() + f4 + bm.M(0.33f)));
            Paint paint2 = v99Var.b;
            paint2.setColor(i);
            paint2.setAlpha(v99Var.d);
            boolean z3 = !z;
            if (v99Var.e != z3) {
                v99Var.e = z3;
                v99Var.a.invalidate();
            }
            v99Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((e61) this.g).c(z);
    }

    public jf4(int i, int i2, dr3 dr3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new if4(this, (byte) 0);
        this.h = new if4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = dr3Var;
    }
}
