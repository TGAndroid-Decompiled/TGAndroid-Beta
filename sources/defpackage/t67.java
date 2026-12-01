package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class t67 extends gm {
    public final v67 a;

    public t67(v67 v67Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = v67Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        v67 v67Var = this.a;
        int i6 = v67Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        v67Var.c.set((int) f, yo8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
