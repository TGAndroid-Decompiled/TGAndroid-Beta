package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class qg4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public qg4(View view) {
        this.h = new Paint(1);
        this.d = new sn(350L, view, h63.h);
        this.f = new ca9(view);
        this.g = new l61(view);
        uo uoVar = new uo(false, false, false);
        this.e = uoVar;
        uoVar.w(nm.M(11.0f));
        uoVar.r(true, true);
        uoVar.setCallback(view);
        uoVar.N = (int) (nm.q.x * 0.3f);
        this.b = false;
        uoVar.t(ki6.M0(2131746003, null), false, true);
        String M0 = ki6.M0(2131746002, null);
        TextPaint textPaint = uoVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(ki6.M0(2131746003, null))));
    }

    public final void a(zf4 zf4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == zf4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (zf4Var.T0 > ((zf4) arrayList.get(i)).T0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, zf4Var);
        } else {
            arrayList.add(zf4Var);
        }
    }

    public final void b(boolean z) {
        is3 is3Var = (is3) this.f;
        pg4 pg4Var = (pg4) this.h;
        if (z) {
            is3Var.a(pg4Var);
            pg4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            is3Var.a(pg4Var);
            is3Var.c(pg4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        ca9 ca9Var = (ca9) this.f;
        uo uoVar = (uo) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746002;
            } else {
                i2 = 2131746003;
            }
            uoVar.t(ki6.M0(i2, null), true, true);
        }
        float c = uoVar.c();
        float M = nm.M(17.66f);
        rectF.set(f - ((int) (c + nm.M(23.66f))), f2 - M, f, f2);
        float a = ((l61) this.g).a(0.02f) * ((sn) this.d).e(z2);
        if (a > 0.0f) {
            paint.setColor(ro2.p(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            uoVar.setBounds((int) (rectF.left + nm.M(6.0f)), (int) rectF.top, (int) (rectF.right - nm.M(17.66f)), (int) rectF.bottom);
            uoVar.u(i);
            uoVar.draw(canvas);
            float M2 = nm.M(14.0f);
            float f4 = M2 / 2.0f;
            ca9Var.setBounds((int) ((rectF.right - nm.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + nm.M(0.33f)), (int) (rectF.right - nm.M(3.33f)), (int) (rectF.centerY() + f4 + nm.M(0.33f)));
            Paint paint2 = ca9Var.b;
            paint2.setColor(i);
            paint2.setAlpha(ca9Var.d);
            boolean z3 = !z;
            if (ca9Var.e != z3) {
                ca9Var.e = z3;
                ca9Var.a.invalidate();
            }
            ca9Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((l61) this.g).c(z);
    }

    public qg4(int i, int i2, is3 is3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new pg4(this, (byte) 0);
        this.h = new pg4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = is3Var;
    }
}
