package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
public final class t04 extends q04 {
    public wd9 i;
    public wd9 j;
    public int k;
    public final sn l;
    public Timer m;
    public final zjb n;
    public final ArrayList o;
    public final u04 p;

    public t04(u04 u04Var) {
        super(u04Var);
        ArrayList arrayList;
        this.p = u04Var;
        this.i = new wd9(u04Var);
        this.j = new wd9(u04Var);
        this.l = new sn(u04Var);
        this.n = new zjb(u04Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = nm.M(44.0f);
        this.c = nm.M(36.0f);
        w04 w04Var = u04Var.f;
        int i = w04.B1;
        ArrayList arrayList2 = zz6.e0(w04Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(af9.b((lsb) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new b23((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((af9) this.o.get(this.k));
        }
        this.l.f(true, 1.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - nm.M(4.0f);
        float f3 = this.b;
        RectF rectF = this.f;
        rectF.set((int) f, (int) M, (int) (f + f3), (int) (M + f3));
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        zjb zjbVar = this.n;
        zjbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        zjbVar.draw(canvas);
        Rect rect = nm.Q;
        float M2 = nm.M(30.0f) / 2.0f;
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
            wd9 wd9Var = this.j;
            wd9Var.h = f5;
            wd9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f4, f4, rectF.centerX(), rectF.bottom);
            wd9 wd9Var2 = this.i;
            wd9Var2.h = f4;
            wd9Var2.a(canvas);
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
            timer2.schedule(new s04(this, (byte) 0), 2000L, 2000L);
        }
    }
}
