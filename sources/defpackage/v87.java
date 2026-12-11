package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class v87 extends an {
    public final x87 a;

    public v87(x87 x87Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = x87Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        x87 x87Var = this.a;
        int i6 = x87Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        x87Var.c.set((int) f, zr8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
