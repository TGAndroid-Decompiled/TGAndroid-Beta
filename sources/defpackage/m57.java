package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class m57 extends hn {
    public final o57 a;

    public m57(o57 o57Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = o57Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        o57 o57Var = this.a;
        int i6 = o57Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        o57Var.c.set((int) f, um8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
