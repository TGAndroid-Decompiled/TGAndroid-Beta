package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class mf7 extends cn {
    public final of7 a;

    public mf7(of7 of7Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = of7Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        of7 of7Var = this.a;
        int i6 = of7Var.H;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        of7Var.c.set((int) f, wz8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
