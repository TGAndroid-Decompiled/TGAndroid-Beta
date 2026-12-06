package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;
public final class fz3 extends cz3 {
    public qa9 i;
    public qa9 j;
    public int k;
    public final zm l;
    public Timer m;
    public final rhb n;
    public final ArrayList o;
    public final gz3 p;

    public fz3(gz3 gz3Var) {
        super(gz3Var);
        ArrayList arrayList;
        this.p = gz3Var;
        this.i = new qa9(gz3Var);
        this.j = new qa9(gz3Var);
        this.l = new zm(gz3Var);
        this.n = new rhb(gz3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = ul.M(44.0f);
        this.c = ul.M(36.0f);
        iz3 iz3Var = gz3Var.f;
        int i = iz3.y1;
        ArrayList arrayList2 = yw6.d0(iz3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(wb9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new g23((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((wb9) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - ul.M(4.0f);
        float f3 = this.b;
        RectF rectF = this.f;
        rectF.set((int) f, (int) M, (int) (f + f3), (int) (M + f3));
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        rhb rhbVar = this.n;
        rhbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        rhbVar.draw(canvas);
        Rect rect = ul.Q;
        float M2 = ul.M(30.0f) / 2.0f;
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
            qa9 qa9Var = this.j;
            qa9Var.h = f4;
            qa9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            qa9 qa9Var2 = this.i;
            qa9Var2.h = e;
            qa9Var2.a(canvas);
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
            timer2.schedule(new ez3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
