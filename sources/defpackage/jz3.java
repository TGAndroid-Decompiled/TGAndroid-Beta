package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;
public final class jz3 extends gz3 {
    public wb9 i;
    public wb9 j;
    public int k;
    public final gn l;
    public Timer m;
    public final nib n;
    public final ArrayList o;
    public final kz3 p;

    public jz3(kz3 kz3Var) {
        super(kz3Var);
        ArrayList arrayList;
        this.p = kz3Var;
        this.i = new wb9(kz3Var);
        this.j = new wb9(kz3Var);
        this.l = new gn(kz3Var);
        this.n = new nib(kz3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = bm.M(44.0f);
        this.c = bm.M(36.0f);
        mz3 mz3Var = kz3Var.f;
        int i = mz3.y1;
        ArrayList arrayList2 = dy6.d0(mz3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(bd9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new l23((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((bd9) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - bm.M(4.0f);
        float f3 = this.b;
        RectF rectF = this.f;
        rectF.set((int) f, (int) M, (int) (f + f3), (int) (M + f3));
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        nib nibVar = this.n;
        nibVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        nibVar.draw(canvas);
        Rect rect = bm.Q;
        float M2 = bm.M(30.0f) / 2.0f;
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
            wb9 wb9Var = this.j;
            wb9Var.h = f4;
            wb9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            wb9 wb9Var2 = this.i;
            wb9Var2.h = e;
            wb9Var2.a(canvas);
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
            timer2.schedule(new iz3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
