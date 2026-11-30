package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;
public final class ix3 extends fx3 {
    public d79 i;
    public d79 j;
    public int k;
    public final mm l;
    public Timer m;
    public final xdb n;
    public final ArrayList o;
    public final jx3 p;

    public ix3(jx3 jx3Var) {
        super(jx3Var);
        ArrayList arrayList;
        this.p = jx3Var;
        this.i = new d79(jx3Var);
        this.j = new d79(jx3Var);
        this.l = new mm(jx3Var);
        this.n = new xdb(jx3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = hl.M(44.0f);
        this.c = hl.M(36.0f);
        lx3 lx3Var = jx3Var.f;
        int i = lx3.C1;
        ArrayList arrayList2 = qu6.d0(lx3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(k89.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new p03((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((k89) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - hl.M(4.0f);
        float f3 = this.b;
        RectF rectF = this.f;
        rectF.set((int) f, (int) M, (int) (f + f3), (int) (M + f3));
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        xdb xdbVar = this.n;
        xdbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        xdbVar.draw(canvas);
        Rect rect = hl.Q;
        float M2 = hl.M(30.0f) / 2.0f;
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
            d79 d79Var = this.j;
            d79Var.h = f4;
            d79Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            d79 d79Var2 = this.i;
            d79Var2.h = e;
            d79Var2.a(canvas);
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
            timer2.schedule(new hx3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
