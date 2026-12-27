package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class qg7 extends ao {
    public final rg7 a;

    public qg7(rg7 rg7Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = rg7Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        rg7 rg7Var = this.a;
        int i6 = rg7Var.H;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        rg7Var.c.set((int) f, g19.h(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
