package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
public final class s04 extends p04 {
    public ec9 i;
    public ec9 j;
    public int k;
    public final sn l;
    public Timer m;
    public final eib n;
    public final ArrayList o;
    public final t04 p;

    public s04(t04 t04Var) {
        super(t04Var);
        ArrayList arrayList;
        this.p = t04Var;
        this.i = new ec9(t04Var);
        this.j = new ec9(t04Var);
        this.l = new sn(t04Var);
        this.n = new eib(t04Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = nm.M(44.0f);
        this.c = nm.M(36.0f);
        v04 v04Var = t04Var.f;
        int i = v04.B1;
        ArrayList arrayList2 = sy6.e0(v04Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(id9.b((dqb) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new a23((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((id9) this.o.get(this.k));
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
        eib eibVar = this.n;
        eibVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        eibVar.draw(canvas);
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
            ec9 ec9Var = this.j;
            ec9Var.h = f5;
            ec9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f4, f4, rectF.centerX(), rectF.bottom);
            ec9 ec9Var2 = this.i;
            ec9Var2.h = f4;
            ec9Var2.a(canvas);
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
            timer2.schedule(new r04(this, (byte) 0), 2000L, 2000L);
        }
    }
}
