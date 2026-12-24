package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class qk4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public qk4(View view) {
        this.h = new Paint(1);
        this.d = new io(350L, view, m93.h);
        this.f = new ij9(view);
        this.g = new v71(view);
        jp jpVar = new jp(false, false, false);
        this.e = jpVar;
        jpVar.w(cn.M(11.0f));
        jpVar.r(true, true);
        jpVar.setCallback(view);
        jpVar.N = (int) (cn.q.x * 0.3f);
        this.b = false;
        jpVar.t(xo6.M0(2131746000, null), false, true);
        String M0 = xo6.M0(2131745999, null);
        TextPaint textPaint = jpVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(xo6.M0(2131746000, null))));
    }

    public final void a(yj4 yj4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == yj4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (yj4Var.X0 > ((yj4) arrayList.get(i)).X0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, yj4Var);
        } else {
            arrayList.add(yj4Var);
        }
    }

    public final void b(boolean z) {
        pv3 pv3Var = (pv3) this.f;
        pk4 pk4Var = (pk4) this.h;
        if (z) {
            pv3Var.a(pk4Var);
            pk4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            pv3Var.a(pk4Var);
            pv3Var.c(pk4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        ij9 ij9Var = (ij9) this.f;
        jp jpVar = (jp) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131745999;
            } else {
                i2 = 2131746000;
            }
            jpVar.t(xo6.M0(i2, null), true, true);
        }
        float c = jpVar.c();
        float M = cn.M(17.66f);
        rectF.set(f - ((int) (c + cn.M(23.66f))), f2 - M, f, f2);
        float a = ((v71) this.g).a(0.02f) * ((io) this.d).e(z2);
        if (a > 0.0f) {
            paint.setColor(or2.p(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            jpVar.setBounds((int) (rectF.left + cn.M(6.0f)), (int) rectF.top, (int) (rectF.right - cn.M(17.66f)), (int) rectF.bottom);
            jpVar.u(i);
            jpVar.draw(canvas);
            float M2 = cn.M(14.0f);
            float f4 = M2 / 2.0f;
            ij9Var.setBounds((int) ((rectF.right - cn.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + cn.M(0.33f)), (int) (rectF.right - cn.M(3.33f)), (int) (rectF.centerY() + f4 + cn.M(0.33f)));
            Paint paint2 = ij9Var.b;
            paint2.setColor(i);
            paint2.setAlpha(ij9Var.d);
            boolean z3 = !z;
            if (ij9Var.e != z3) {
                ij9Var.e = z3;
                ij9Var.a.invalidate();
            }
            ij9Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((v71) this.g).c(z);
    }

    public qk4(int i, int i2, pv3 pv3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new pk4(this, (byte) 0);
        this.h = new pk4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = pv3Var;
    }
}
