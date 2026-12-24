package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;
public final class a44 extends x34 {
    public kl9 i;
    public kl9 j;
    public int k;
    public final io l;
    public Timer m;
    public final ztb n;
    public final ArrayList o;
    public final b44 p;

    public a44(b44 b44Var) {
        super(b44Var);
        ArrayList arrayList;
        this.p = b44Var;
        this.i = new kl9(b44Var);
        this.j = new kl9(b44Var);
        this.l = new io(b44Var);
        this.n = new ztb(b44Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = cn.M(44.0f);
        this.c = cn.M(36.0f);
        d44 d44Var = b44Var.f;
        int i = d44.B1;
        ArrayList arrayList2 = x57.e0(d44Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(pm9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new d53((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((pm9) this.o.get(this.k));
        }
        this.l.f(true, 1.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - cn.M(4.0f);
        float f3 = this.b;
        RectF rectF = this.f;
        rectF.set((int) f, (int) M, (int) (f + f3), (int) (M + f3));
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        ztb ztbVar = this.n;
        ztbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ztbVar.draw(canvas);
        Rect rect = cn.Q;
        float M2 = cn.M(30.0f) / 2.0f;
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
            kl9 kl9Var = this.j;
            kl9Var.h = f5;
            kl9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f4, f4, rectF.centerX(), rectF.bottom);
            kl9 kl9Var2 = this.i;
            kl9Var2.h = f4;
            kl9Var2.a(canvas);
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
            timer2.schedule(new z34(this, (byte) 0), 2000L, 2000L);
        }
    }
}
