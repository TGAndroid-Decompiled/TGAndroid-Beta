package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class rg4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public rg4(View view) {
        this.h = new Paint(1);
        this.d = new sn(350L, view, i63.h);
        this.f = new vb9(view);
        this.g = new m61(view);
        uo uoVar = new uo(false, false, false);
        this.e = uoVar;
        uoVar.w(nm.M(11.0f));
        uoVar.r(true, true);
        uoVar.setCallback(view);
        uoVar.N = (int) (nm.q.x * 0.3f);
        this.b = false;
        uoVar.t(fj6.M0(2131745970, null), false, true);
        String M0 = fj6.M0(2131745969, null);
        TextPaint textPaint = uoVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(fj6.M0(2131745970, null))));
    }

    public final void a(ag4 ag4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == ag4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (ag4Var.T0 > ((ag4) arrayList.get(i)).T0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, ag4Var);
        } else {
            arrayList.add(ag4Var);
        }
    }

    public final void b(boolean z) {
        js3 js3Var = (js3) this.f;
        qg4 qg4Var = (qg4) this.h;
        if (z) {
            js3Var.a(qg4Var);
            qg4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            js3Var.a(qg4Var);
            js3Var.c(qg4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        vb9 vb9Var = (vb9) this.f;
        uo uoVar = (uo) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131745969;
            } else {
                i2 = 2131745970;
            }
            uoVar.t(fj6.M0(i2, null), true, true);
        }
        float c = uoVar.c();
        float M = nm.M(17.66f);
        rectF.set(f - ((int) (c + nm.M(23.66f))), f2 - M, f, f2);
        float a = ((m61) this.g).a(0.02f) * ((sn) this.d).e(z2);
        if (a > 0.0f) {
            paint.setColor(so2.p(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            uoVar.setBounds((int) (rectF.left + nm.M(6.0f)), (int) rectF.top, (int) (rectF.right - nm.M(17.66f)), (int) rectF.bottom);
            uoVar.u(i);
            uoVar.draw(canvas);
            float M2 = nm.M(14.0f);
            float f4 = M2 / 2.0f;
            vb9Var.setBounds((int) ((rectF.right - nm.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + nm.M(0.33f)), (int) (rectF.right - nm.M(3.33f)), (int) (rectF.centerY() + f4 + nm.M(0.33f)));
            Paint paint2 = vb9Var.b;
            paint2.setColor(i);
            paint2.setAlpha(vb9Var.d);
            boolean z3 = !z;
            if (vb9Var.e != z3) {
                vb9Var.e = z3;
                vb9Var.a.invalidate();
            }
            vb9Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((m61) this.g).c(z);
    }

    public rg4(int i, int i2, js3 js3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new qg4(this, (byte) 0);
        this.h = new qg4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = js3Var;
    }
}
