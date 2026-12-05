package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;
public final class bz3 extends yy3 {
    public ha9 i;
    public ha9 j;
    public int k;
    public final um l;
    public Timer m;
    public final ihb n;
    public final ArrayList o;
    public final cz3 p;

    public bz3(cz3 cz3Var) {
        super(cz3Var);
        ArrayList arrayList;
        this.p = cz3Var;
        this.i = new ha9(cz3Var);
        this.j = new ha9(cz3Var);
        this.l = new um(cz3Var);
        this.n = new ihb(cz3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = pl.M(44.0f);
        this.c = pl.M(36.0f);
        ez3 ez3Var = cz3Var.f;
        int i = ez3.y1;
        ArrayList arrayList2 = sw6.d0(ez3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(nb9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new b23((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((nb9) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - pl.M(4.0f);
        float f3 = this.b;
        RectF rectF = this.f;
        rectF.set((int) f, (int) M, (int) (f + f3), (int) (M + f3));
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        ihb ihbVar = this.n;
        ihbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ihbVar.draw(canvas);
        Rect rect = pl.Q;
        float M2 = pl.M(30.0f) / 2.0f;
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
            ha9 ha9Var = this.j;
            ha9Var.h = f4;
            ha9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            ha9 ha9Var2 = this.i;
            ha9Var2.h = e;
            ha9Var2.a(canvas);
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
            timer2.schedule(new az3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
