package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;
public final class v34 extends s34 {
    public el9 i;
    public el9 j;
    public int k;
    public final go l;
    public Timer m;
    public final stb n;
    public final ArrayList o;
    public final w34 p;

    public v34(w34 w34Var) {
        super(w34Var);
        ArrayList arrayList;
        this.p = w34Var;
        this.i = new el9(w34Var);
        this.j = new el9(w34Var);
        this.l = new go(w34Var);
        this.n = new stb(w34Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = an.M(44.0f);
        this.c = an.M(36.0f);
        y34 y34Var = w34Var.f;
        int i = y34.B1;
        ArrayList arrayList2 = q57.e0(y34Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(jm9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new v43((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((jm9) this.o.get(this.k));
        }
        this.l.f(true, 1.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - an.M(4.0f);
        float f3 = this.b;
        RectF rectF = this.f;
        rectF.set((int) f, (int) M, (int) (f + f3), (int) (M + f3));
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        stb stbVar = this.n;
        stbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        stbVar.draw(canvas);
        Rect rect = an.Q;
        float M2 = an.M(30.0f) / 2.0f;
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
            el9 el9Var = this.j;
            el9Var.h = f5;
            el9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f4, f4, rectF.centerX(), rectF.bottom);
            el9 el9Var2 = this.i;
            el9Var2.h = f4;
            el9Var2.a(canvas);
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
            timer2.schedule(new u34(this, (byte) 0), 2000L, 2000L);
        }
    }
}
