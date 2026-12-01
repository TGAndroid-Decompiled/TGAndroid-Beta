package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class s67 extends gm {
    public final u67 a;

    public s67(u67 u67Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = u67Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        u67 u67Var = this.a;
        int i6 = u67Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        u67Var.c.set((int) f, vo8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
