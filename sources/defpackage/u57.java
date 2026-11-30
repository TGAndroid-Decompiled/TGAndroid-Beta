package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class u57 extends hm {
    public final w57 a;

    public u57(w57 w57Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = w57Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        w57 w57Var = this.a;
        int i6 = w57Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        w57Var.c.set((int) f, tn8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
