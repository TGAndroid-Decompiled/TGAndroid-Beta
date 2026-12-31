package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
public final class cz3 extends zy3 {
    public l89 i;
    public l89 j;
    public int k;
    public final un l;
    public Timer m;
    public final vcb n;
    public final ArrayList o;
    public final dz3 p;

    public cz3(dz3 dz3Var) {
        super(dz3Var);
        ArrayList arrayList;
        this.p = dz3Var;
        this.i = new l89(dz3Var);
        this.j = new l89(dz3Var);
        this.l = new un(dz3Var);
        this.n = new vcb(dz3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = pm.M(44.0f);
        this.c = pm.M(36.0f);
        fz3 fz3Var = dz3Var.f;
        int i = fz3.B1;
        ArrayList arrayList2 = cw6.e0(fz3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(p99.b((blb) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new m03((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((p99) this.o.get(this.k));
        }
        this.l.f(true, 1.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - pm.M(4.0f);
        float f3 = this.b;
        RectF rectF = this.f;
        rectF.set((int) f, (int) M, (int) (f + f3), (int) (M + f3));
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        vcb vcbVar = this.n;
        vcbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        vcbVar.draw(canvas);
        Rect rect = pm.Q;
        float M2 = pm.M(30.0f) / 2.0f;
        rect.set((int) (rectF.centerX() - M2), (int) (rectF.centerY() - M2), (int) (rectF.centerX() + M2), (int) (rectF.centerY() + M2));
        float f4 = this.l.f(false, 1.0f);
        this.j.c(rect);
        this.i.c(rect);
        if (f4 == 1.0f) {
            this.i.a(canvas);
        } else {
            canvas.save();
            float f5 = 1.0f - f4;
            canvas.scale(f5, f5, rectF.centerX(), rectF.top);
            l89 l89Var = this.j;
            l89Var.h = f5;
            l89Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f4, f4, rectF.centerX(), rectF.bottom);
            l89 l89Var2 = this.i;
            l89Var2.h = f4;
            l89Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        this.i.b(z);
        this.j.b(z);
        Timer timer = this.m;
        if (timer != null) {
            timer.cancel();
            this.m = null;
        }
        if (z) {
            Timer timer2 = new Timer();
            this.m = timer2;
            timer2.schedule(new bz3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
