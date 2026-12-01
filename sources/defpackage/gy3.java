package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;
public final class gy3 extends dy3 {
    public g89 i;
    public g89 j;
    public int k;
    public final lm l;
    public Timer m;
    public final bfb n;
    public final ArrayList o;
    public final hy3 p;

    public gy3(hy3 hy3Var) {
        super(hy3Var);
        ArrayList arrayList;
        this.p = hy3Var;
        this.i = new g89(hy3Var);
        this.j = new g89(hy3Var);
        this.l = new lm(hy3Var);
        this.n = new bfb(hy3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = gl.M(44.0f);
        this.c = gl.M(36.0f);
        jy3 jy3Var = hy3Var.f;
        int i = jy3.y1;
        ArrayList arrayList2 = ov6.d0(jy3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(m99.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new i13((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((m99) this.o.get(this.k));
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
        bfb bfbVar = this.n;
        bfbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        bfbVar.draw(canvas);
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
            g89 g89Var = this.j;
            g89Var.h = f4;
            g89Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            g89 g89Var2 = this.i;
            g89Var2.h = e;
            g89Var2.a(canvas);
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
            timer2.schedule(new fy3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
