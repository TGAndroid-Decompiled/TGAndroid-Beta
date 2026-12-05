package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class bf4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public bf4(View view) {
        this.h = new Paint(1);
        this.d = new um(350L, view, j63.h);
        this.f = new h89(view);
        this.g = new u51(view);
        un unVar = new un(false, false, false);
        this.e = unVar;
        unVar.w(pl.M(11.0f));
        unVar.r(true, true);
        unVar.setCallback(view);
        unVar.N = (int) (pl.q.x * 0.3f);
        this.b = false;
        unVar.t(ag6.M0(2131746113, null), false, true);
        String M0 = ag6.M0(2131746112, null);
        TextPaint textPaint = unVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(ag6.M0(2131746113, null))));
    }

    public final void a(je4 je4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == je4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (je4Var.W0 > ((je4) arrayList.get(i)).W0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, je4Var);
        } else {
            arrayList.add(je4Var);
        }
    }

    public final void b(boolean z) {
        vq3 vq3Var = (vq3) this.f;
        af4 af4Var = (af4) this.h;
        if (z) {
            vq3Var.a(af4Var);
            af4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            vq3Var.a(af4Var);
            vq3Var.c(af4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        h89 h89Var = (h89) this.f;
        un unVar = (un) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746112;
            } else {
                i2 = 2131746113;
            }
            unVar.t(ag6.M0(i2, null), true, true);
        }
        float c = unVar.c();
        float M = pl.M(17.66f);
        rectF.set(f - ((int) (c + pl.M(23.66f))), f2 - M, f, f2);
        float a = ((u51) this.g).a(0.02f) * ((um) this.d).d(z2);
        if (a > 0.0f) {
            paint.setColor(mo2.o(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            unVar.setBounds((int) (rectF.left + pl.M(6.0f)), (int) rectF.top, (int) (rectF.right - pl.M(17.66f)), (int) rectF.bottom);
            unVar.u(i);
            unVar.draw(canvas);
            float M2 = pl.M(14.0f);
            float f4 = M2 / 2.0f;
            h89Var.setBounds((int) ((rectF.right - pl.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + pl.M(0.33f)), (int) (rectF.right - pl.M(3.33f)), (int) (rectF.centerY() + f4 + pl.M(0.33f)));
            Paint paint2 = h89Var.b;
            paint2.setColor(i);
            paint2.setAlpha(h89Var.d);
            boolean z3 = !z;
            if (h89Var.e != z3) {
                h89Var.e = z3;
                h89Var.a.invalidate();
            }
            h89Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((u51) this.g).c(z);
    }

    public bf4(int i, int i2, vq3 vq3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new af4(this, (byte) 0);
        this.h = new af4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = vq3Var;
    }
}
