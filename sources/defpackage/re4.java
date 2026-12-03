package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class re4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public re4(View view) {
        this.h = new Paint(1);
        this.d = new tm(350L, view, j63.h);
        this.f = new x69(view);
        this.g = new t51(view);
        tn tnVar = new tn(false, false, false);
        this.e = tnVar;
        tnVar.w(ol.M(11.0f));
        tnVar.r(true, true);
        tnVar.setCallback(view);
        tnVar.N = (int) (ol.q.x * 0.3f);
        this.b = false;
        tnVar.t(of6.M0(2131746153, null), false, true);
        String M0 = of6.M0(2131746152, null);
        TextPaint textPaint = tnVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(of6.M0(2131746153, null))));
    }

    public final void a(zd4 zd4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == zd4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (zd4Var.W0 > ((zd4) arrayList.get(i)).W0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, zd4Var);
        } else {
            arrayList.add(zd4Var);
        }
    }

    public final void b(boolean z) {
        uq3 uq3Var = (uq3) this.f;
        qe4 qe4Var = (qe4) this.h;
        if (z) {
            uq3Var.a(qe4Var);
            qe4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            uq3Var.a(qe4Var);
            uq3Var.d(qe4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        x69 x69Var = (x69) this.f;
        tn tnVar = (tn) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746152;
            } else {
                i2 = 2131746153;
            }
            tnVar.t(of6.M0(i2, null), true, true);
        }
        float c = tnVar.c();
        float M = ol.M(17.66f);
        rectF.set(f - ((int) (c + ol.M(23.66f))), f2 - M, f, f2);
        float a = ((t51) this.g).a(0.02f) * ((tm) this.d).d(z2);
        if (a > 0.0f) {
            paint.setColor(lo2.o(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            tnVar.setBounds((int) (rectF.left + ol.M(6.0f)), (int) rectF.top, (int) (rectF.right - ol.M(17.66f)), (int) rectF.bottom);
            tnVar.u(i);
            tnVar.draw(canvas);
            float M2 = ol.M(14.0f);
            float f4 = M2 / 2.0f;
            x69Var.setBounds((int) ((rectF.right - ol.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + ol.M(0.33f)), (int) (rectF.right - ol.M(3.33f)), (int) (rectF.centerY() + f4 + ol.M(0.33f)));
            Paint paint2 = x69Var.b;
            paint2.setColor(i);
            paint2.setAlpha(x69Var.d);
            boolean z3 = !z;
            if (x69Var.e != z3) {
                x69Var.e = z3;
                x69Var.a.invalidate();
            }
            x69Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((t51) this.g).c(z);
    }

    public re4(int i, int i2, uq3 uq3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new qe4(this, (byte) 0);
        this.h = new qe4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = uq3Var;
    }
}
