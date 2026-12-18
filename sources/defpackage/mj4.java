package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class mj4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public mj4(View view) {
        this.h = new Paint(1);
        this.d = new hn(350L, view, i83.h);
        this.f = new oh9(view);
        this.g = new v61(view);
        jo joVar = new jo(false, false, false);
        this.e = joVar;
        joVar.w(cm.M(11.0f));
        joVar.r(true, true);
        joVar.setCallback(view);
        joVar.N = (int) (cm.q.x * 0.3f);
        this.b = false;
        joVar.t(on6.M0(2131746045, null), false, true);
        String M0 = on6.M0(2131746044, null);
        TextPaint textPaint = joVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(on6.M0(2131746045, null))));
    }

    public final void a(ui4 ui4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == ui4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (ui4Var.W0 > ((ui4) arrayList.get(i)).W0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, ui4Var);
        } else {
            arrayList.add(ui4Var);
        }
    }

    public final void b(boolean z) {
        iu3 iu3Var = (iu3) this.f;
        lj4 lj4Var = (lj4) this.h;
        if (z) {
            iu3Var.a(lj4Var);
            lj4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            iu3Var.a(lj4Var);
            iu3Var.c(lj4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        oh9 oh9Var = (oh9) this.f;
        jo joVar = (jo) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746044;
            } else {
                i2 = 2131746045;
            }
            joVar.t(on6.M0(i2, null), true, true);
        }
        float c = joVar.c();
        float M = cm.M(17.66f);
        rectF.set(f - ((int) (c + cm.M(23.66f))), f2 - M, f, f2);
        float a = ((v61) this.g).a(0.02f) * ((hn) this.d).d(z2);
        if (a > 0.0f) {
            paint.setColor(lq2.o(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            joVar.setBounds((int) (rectF.left + cm.M(6.0f)), (int) rectF.top, (int) (rectF.right - cm.M(17.66f)), (int) rectF.bottom);
            joVar.u(i);
            joVar.draw(canvas);
            float M2 = cm.M(14.0f);
            float f4 = M2 / 2.0f;
            oh9Var.setBounds((int) ((rectF.right - cm.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + cm.M(0.33f)), (int) (rectF.right - cm.M(3.33f)), (int) (rectF.centerY() + f4 + cm.M(0.33f)));
            Paint paint2 = oh9Var.b;
            paint2.setColor(i);
            paint2.setAlpha(oh9Var.d);
            boolean z3 = !z;
            if (oh9Var.e != z3) {
                oh9Var.e = z3;
                oh9Var.a.invalidate();
            }
            oh9Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((v61) this.g).c(z);
    }

    public mj4(int i, int i2, iu3 iu3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new lj4(this, (byte) 0);
        this.h = new lj4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = iu3Var;
    }
}
