package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class bhc extends kt2 {
    public final byte d;

    public bhc(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override
    public final void H(Canvas canvas, e6d e6dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = e6dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(e6dVar.a);
                canvas.save();
                canvas.concat(e6dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, e6dVar.c(), e6dVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(e6dVar.b());
                paint2.setAlpha(e6dVar.a);
                canvas.drawRect(e6dVar.b, paint2);
                b(canvas, e6dVar.c(), e6dVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(e6dVar.j);
                paint3.setAlpha(e6dVar.a);
                canvas.drawRect(e6dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(e6dVar.e());
                Bitmap bitmap = e6dVar.k;
                paint4.setAlpha(e6dVar.a);
                canvas.save();
                canvas.concat(e6dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
