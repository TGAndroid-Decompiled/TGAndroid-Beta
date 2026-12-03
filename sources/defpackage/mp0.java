package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class mp0 extends View {
    public final stb a;
    public final np0 b;
    public final b4c c;
    public int d;
    public float e;

    public mp0(int i, stb stbVar, Context context) {
        super(context);
        this.a = stbVar;
        this.b = new np0(i, stbVar, context);
        b4c b4cVar = new b4c(i, this, stbVar, true);
        this.c = b4cVar;
        b4cVar.e = new nqb("", 14.0f, pl.o());
    }

    public final void a(float f, int i) {
        this.d = i;
        this.e = f;
    }

    public int getSideMenuWidth() {
        return 0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int sideMenuWidth = getSideMenuWidth();
        int measuredWidth = getMeasuredWidth();
        np0 np0Var = this.b;
        int i = ((measuredWidth - np0Var.h) + sideMenuWidth) / 2;
        int M = pl.M(34.0f);
        int measuredWidth2 = getMeasuredWidth();
        float f = sideMenuWidth;
        float f2 = f / 2.0f;
        int i2 = this.d;
        float f3 = this.e;
        stb stbVar = this.a;
        if (stbVar != null) {
            stbVar.c(f2, f3, measuredWidth2, i2);
        } else {
            wtb.q(f2, f3, measuredWidth2, i2);
        }
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        np0Var.setBounds(i, M, np0Var.h + i, np0Var.i + M);
        np0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), op8.E(40.0f, this.b.i, 1073741824));
    }

    public void setDialogId(long j) {
        np0 np0Var = this.b;
        nqb nqbVar = np0Var.d;
        TLRPC.User X1 = ah7.s1(np0Var.b).X1(Long.valueOf(j));
        nqb nqbVar2 = np0Var.e;
        nqbVar2.l(1);
        nqbVar2.o(9999.0f);
        nqbVar2.p(qf6.a0(null, null, 2131753055, mhc.r(X1)));
        float b = (nqbVar2.b() / 2.0f) * 1.2f;
        nqbVar2.l(4);
        float f = (int) (pl.q.x * 0.95f);
        nqbVar2.o(Math.min(f, b));
        if (nqbVar2.b.getLineCount() > 2) {
            nqbVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, nqbVar2.b()), nqbVar.b()) + pl.M(32.0f), f);
        float h = nqbVar.h();
        float h2 = nqbVar2.h();
        np0Var.h = (int) min;
        np0Var.i = (int) (h2 + h + pl.M(17.0f) + 0.0f + pl.M(70.0f) + pl.M(14.0f) + pl.M(4.0f) + pl.M(2.0f) + pl.M(20.0f) + pl.M(5.0f));
    }
}
