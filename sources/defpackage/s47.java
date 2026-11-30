package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class s47 extends gm {
    public final u47 a;

    public s47(u47 u47Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = u47Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        u47 u47Var = this.a;
        int i6 = u47Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        u47Var.c.set((int) f, km8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
