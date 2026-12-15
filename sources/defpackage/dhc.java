package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class dhc extends kt2 {
    public final byte d;

    public dhc(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override
    public final void H(Canvas canvas, g6d g6dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = g6dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(g6dVar.a);
                canvas.save();
                canvas.concat(g6dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, g6dVar.c(), g6dVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(g6dVar.b());
                paint2.setAlpha(g6dVar.a);
                canvas.drawRect(g6dVar.b, paint2);
                b(canvas, g6dVar.c(), g6dVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(g6dVar.j);
                paint3.setAlpha(g6dVar.a);
                canvas.drawRect(g6dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(g6dVar.e());
                Bitmap bitmap = g6dVar.k;
                paint4.setAlpha(g6dVar.a);
                canvas.save();
                canvas.concat(g6dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
