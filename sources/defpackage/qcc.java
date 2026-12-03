package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class qcc extends ps2 {
    public final byte d;

    public qcc(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override
    public final void F(Canvas canvas, s1d s1dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = s1dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(s1dVar.a);
                canvas.save();
                canvas.concat(s1dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, s1dVar.c(), s1dVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(s1dVar.b());
                paint2.setAlpha(s1dVar.a);
                canvas.drawRect(s1dVar.b, paint2);
                b(canvas, s1dVar.c(), s1dVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(s1dVar.j);
                paint3.setAlpha(s1dVar.a);
                canvas.drawRect(s1dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(s1dVar.e());
                Bitmap bitmap = s1dVar.k;
                paint4.setAlpha(s1dVar.a);
                canvas.save();
                canvas.concat(s1dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
