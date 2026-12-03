package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class rcc extends qs2 {
    public final byte d;

    public rcc(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override
    public final void F(Canvas canvas, t1d t1dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = t1dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(t1dVar.a);
                canvas.save();
                canvas.concat(t1dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, t1dVar.c(), t1dVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(t1dVar.b());
                paint2.setAlpha(t1dVar.a);
                canvas.drawRect(t1dVar.b, paint2);
                b(canvas, t1dVar.c(), t1dVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(t1dVar.j);
                paint3.setAlpha(t1dVar.a);
                canvas.drawRect(t1dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(t1dVar.e());
                Bitmap bitmap = t1dVar.k;
                paint4.setAlpha(t1dVar.a);
                canvas.save();
                canvas.concat(t1dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
