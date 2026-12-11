package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class bfc extends ys2 {
    public final byte d;

    public bfc(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override
    public final void E(Canvas canvas, b4d b4dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = b4dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(b4dVar.a);
                canvas.save();
                canvas.concat(b4dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, b4dVar.c(), b4dVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(b4dVar.b());
                paint2.setAlpha(b4dVar.a);
                canvas.drawRect(b4dVar.b, paint2);
                b(canvas, b4dVar.c(), b4dVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(b4dVar.j);
                paint3.setAlpha(b4dVar.a);
                canvas.drawRect(b4dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(b4dVar.e());
                Bitmap bitmap = b4dVar.k;
                paint4.setAlpha(b4dVar.a);
                canvas.save();
                canvas.concat(b4dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
