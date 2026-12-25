package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class ok4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ok4(View view) {
        this.h = new Paint(1);
        this.d = new io(350L, view, k93.h);
        this.f = new ii9(view);
        this.g = new t71(view);
        jp jpVar = new jp(false, false, false);
        this.e = jpVar;
        jpVar.w(cn.M(11.0f));
        jpVar.r(true, true);
        jpVar.setCallback(view);
        jpVar.N = (int) (cn.q.x * 0.3f);
        this.b = false;
        jpVar.t(uo6.M0(2131746003, null), false, true);
        String M0 = uo6.M0(2131746002, null);
        TextPaint textPaint = jpVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(uo6.M0(2131746003, null))));
    }

    public final void a(wj4 wj4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == wj4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (wj4Var.X0 > ((wj4) arrayList.get(i)).X0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, wj4Var);
        } else {
            arrayList.add(wj4Var);
        }
    }

    public final void b(boolean z) {
        nv3 nv3Var = (nv3) this.f;
        nk4 nk4Var = (nk4) this.h;
        if (z) {
            nv3Var.a(nk4Var);
            nk4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            nv3Var.a(nk4Var);
            nv3Var.c(nk4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        ii9 ii9Var = (ii9) this.f;
        jp jpVar = (jp) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746002;
            } else {
                i2 = 2131746003;
            }
            jpVar.t(uo6.M0(i2, null), true, true);
        }
        float c = jpVar.c();
        float M = cn.M(17.66f);
        rectF.set(f - ((int) (c + cn.M(23.66f))), f2 - M, f, f2);
        float a = ((t71) this.g).a(0.02f) * ((io) this.d).e(z2);
        if (a > 0.0f) {
            paint.setColor(mr2.p(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            jpVar.setBounds((int) (rectF.left + cn.M(6.0f)), (int) rectF.top, (int) (rectF.right - cn.M(17.66f)), (int) rectF.bottom);
            jpVar.u(i);
            jpVar.draw(canvas);
            float M2 = cn.M(14.0f);
            float f4 = M2 / 2.0f;
            ii9Var.setBounds((int) ((rectF.right - cn.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + cn.M(0.33f)), (int) (rectF.right - cn.M(3.33f)), (int) (rectF.centerY() + f4 + cn.M(0.33f)));
            Paint paint2 = ii9Var.b;
            paint2.setColor(i);
            paint2.setAlpha(ii9Var.d);
            boolean z3 = !z;
            if (ii9Var.e != z3) {
                ii9Var.e = z3;
                ii9Var.a.invalidate();
            }
            ii9Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((t71) this.g).c(z);
    }

    public ok4(int i, int i2, nv3 nv3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new nk4(this, (byte) 0);
        this.h = new nk4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = nv3Var;
    }
}
