package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;
public final class fx3 extends cx3 {
    public x59 i;
    public x59 j;
    public int k;
    public final lm l;
    public Timer m;
    public final rcb n;
    public final ArrayList o;
    public final gx3 p;

    public fx3(gx3 gx3Var) {
        super(gx3Var);
        ArrayList arrayList;
        this.p = gx3Var;
        this.i = new x59(gx3Var);
        this.j = new x59(gx3Var);
        this.l = new lm(gx3Var);
        this.n = new rcb(gx3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = gl.M(44.0f);
        this.c = gl.M(36.0f);
        ix3 ix3Var = gx3Var.f;
        int i = ix3.C1;
        ArrayList arrayList2 = ot6.d0(ix3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(e79.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new o03((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((e79) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - gl.M(4.0f);
        float f3 = this.b;
        RectF rectF = this.f;
        rectF.set((int) f, (int) M, (int) (f + f3), (int) (M + f3));
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        rcb rcbVar = this.n;
        rcbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        rcbVar.draw(canvas);
        Rect rect = gl.Q;
        float M2 = gl.M(30.0f) / 2.0f;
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
            x59 x59Var = this.j;
            x59Var.h = f4;
            x59Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            x59 x59Var2 = this.i;
            x59Var2.h = e;
            x59Var2.a(canvas);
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
            timer2.schedule(new ex3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
