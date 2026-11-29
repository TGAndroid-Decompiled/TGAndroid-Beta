package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class cd4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public cd4(View view) {
        this.h = new Paint(1);
        this.d = new mn(350L, view, r53.h);
        this.f = new d49(view);
        this.g = new v51(view);
        io ioVar = new io(false, false, false);
        this.e = ioVar;
        ioVar.w(hm.L(11.0f));
        ioVar.r(true, true);
        ioVar.setCallback(view);
        ioVar.N = (int) (hm.q.x * 0.3f);
        this.b = false;
        ioVar.t(nd6.M0(2131746134, null), false, true);
        String M0 = nd6.M0(2131746133, null);
        TextPaint textPaint = ioVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(nd6.M0(2131746134, null))));
    }

    public final void a(kc4 kc4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == kc4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (kc4Var.W0 > ((kc4) arrayList.get(i)).W0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, kc4Var);
        } else {
            arrayList.add(kc4Var);
        }
    }

    public final void b(boolean z) {
        aq3 aq3Var = (aq3) this.f;
        bd4 bd4Var = (bd4) this.h;
        if (z) {
            aq3Var.a(bd4Var);
            bd4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            aq3Var.a(bd4Var);
            aq3Var.d(bd4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        d49 d49Var = (d49) this.f;
        io ioVar = (io) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746133;
            } else {
                i2 = 2131746134;
            }
            ioVar.t(nd6.M0(i2, null), true, true);
        }
        float c = ioVar.c();
        float L = hm.L(17.66f);
        rectF.set(f - ((int) (c + hm.L(23.66f))), f2 - L, f, f2);
        float a = ((v51) this.g).a(0.02f) * ((mn) this.d).d(z2);
        if (a > 0.0f) {
            paint.setColor(co2.p(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = L / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            ioVar.setBounds((int) (rectF.left + hm.L(6.0f)), (int) rectF.top, (int) (rectF.right - hm.L(17.66f)), (int) rectF.bottom);
            ioVar.u(i);
            ioVar.draw(canvas);
            float L2 = hm.L(14.0f);
            float f4 = L2 / 2.0f;
            d49Var.setBounds((int) ((rectF.right - hm.L(3.33f)) - L2), (int) ((rectF.centerY() - f4) + hm.L(0.33f)), (int) (rectF.right - hm.L(3.33f)), (int) (rectF.centerY() + f4 + hm.L(0.33f)));
            Paint paint2 = d49Var.b;
            paint2.setColor(i);
            paint2.setAlpha(d49Var.d);
            boolean z3 = !z;
            if (d49Var.e != z3) {
                d49Var.e = z3;
                d49Var.a.invalidate();
            }
            d49Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((v51) this.g).c(z);
    }

    public cd4(int i, int i2, aq3 aq3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new bd4(this, (byte) 0);
        this.h = new bd4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = aq3Var;
    }
}
