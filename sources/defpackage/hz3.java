package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;
public final class hz3 extends ez3 {
    public nb9 i;
    public nb9 j;
    public int k;
    public final fn l;
    public Timer m;
    public final hib n;
    public final ArrayList o;
    public final iz3 p;

    public hz3(iz3 iz3Var) {
        super(iz3Var);
        ArrayList arrayList;
        this.p = iz3Var;
        this.i = new nb9(iz3Var);
        this.j = new nb9(iz3Var);
        this.l = new fn(iz3Var);
        this.n = new hib(iz3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = am.M(44.0f);
        this.c = am.M(36.0f);
        kz3 kz3Var = iz3Var.f;
        int i = kz3.y1;
        ArrayList arrayList2 = rx6.d0(kz3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(sc9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new j23((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((sc9) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - am.M(4.0f);
        float f3 = this.b;
        RectF rectF = this.f;
        rectF.set((int) f, (int) M, (int) (f + f3), (int) (M + f3));
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        hib hibVar = this.n;
        hibVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        hibVar.draw(canvas);
        Rect rect = am.Q;
        float M2 = am.M(30.0f) / 2.0f;
        rect.set((int) (rectF.centerX() - M2), (int) (rectF.centerY() - M2), (int) (rectF.centerX() + M2), (int) (rectF.centerY() + M2));
        float e = this.l.e(false, 1.0f);
        this.j.c(rect);
        this.i.c(rect);
        if (e == 1.0f) {
            this.i.a(canvas);
        } else {
            canvas.save();
            float f4 = 1.0f - e;
            canvas.scale(f4, f4, rectF.centerX(), rectF.top);
            nb9 nb9Var = this.j;
            nb9Var.h = f4;
            nb9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            nb9 nb9Var2 = this.i;
            nb9Var2.h = e;
            nb9Var2.a(canvas);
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
            timer2.schedule(new gz3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
