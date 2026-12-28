package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class s97 extends nn {
    public final t97 a;

    public s97(t97 t97Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = t97Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        t97 t97Var = this.a;
        int i6 = t97Var.H;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        t97Var.c.set((int) f, vs8.h(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
