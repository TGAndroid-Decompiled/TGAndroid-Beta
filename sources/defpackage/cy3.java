package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;
public final class cy3 extends zx3 {
    public f69 i;
    public f69 j;
    public int k;
    public final mn l;
    public Timer m;
    public final zcb n;
    public final ArrayList o;
    public final dy3 p;

    public cy3(dy3 dy3Var) {
        super(dy3Var);
        ArrayList arrayList;
        this.p = dy3Var;
        this.i = new f69(dy3Var);
        this.j = new f69(dy3Var);
        this.l = new mn(dy3Var);
        this.n = new zcb(dy3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = hm.L(44.0f);
        this.c = hm.L(36.0f);
        fy3 fy3Var = dy3Var.f;
        int i = fy3.C1;
        ArrayList arrayList2 = iu6.d0(fy3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(l79.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new k13((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((l79) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        float L = f2 - hm.L(4.0f);
        float f3 = this.b;
        RectF rectF = this.f;
        rectF.set((int) f, (int) L, (int) (f + f3), (int) (L + f3));
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        zcb zcbVar = this.n;
        zcbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        zcbVar.draw(canvas);
        Rect rect = hm.Q;
        float L2 = hm.L(30.0f) / 2.0f;
        rect.set((int) (rectF.centerX() - L2), (int) (rectF.centerY() - L2), (int) (rectF.centerX() + L2), (int) (rectF.centerY() + L2));
        float e = this.l.e(false, 1.0f);
        this.j.c(rect);
        this.i.c(rect);
        if (e == 1.0f) {
            this.i.a(canvas);
        } else {
            canvas.save();
            float f4 = 1.0f - e;
            canvas.scale(f4, f4, rectF.centerX(), rectF.top);
            f69 f69Var = this.j;
            f69Var.h = f4;
            f69Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            f69 f69Var2 = this.i;
            f69Var2.h = e;
            f69Var2.a(canvas);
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
            timer2.schedule(new by3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
