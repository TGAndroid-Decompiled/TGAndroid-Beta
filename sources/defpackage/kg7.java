package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class kg7 extends co {
    public final mg7 a;

    public kg7(mg7 mg7Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = mg7Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        mg7 mg7Var = this.a;
        int i6 = mg7Var.H;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        mg7Var.c.set((int) f, k09.h(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
