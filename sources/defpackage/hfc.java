package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class hfc extends zs2 {
    public final byte d;

    public hfc(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override
    public final void G(Canvas canvas, l4d l4dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = l4dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(l4dVar.a);
                canvas.save();
                canvas.concat(l4dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, l4dVar.c(), l4dVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(l4dVar.b());
                paint2.setAlpha(l4dVar.a);
                canvas.drawRect(l4dVar.b, paint2);
                b(canvas, l4dVar.c(), l4dVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(l4dVar.j);
                paint3.setAlpha(l4dVar.a);
                canvas.drawRect(l4dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(l4dVar.e());
                Bitmap bitmap = l4dVar.k;
                paint4.setAlpha(l4dVar.a);
                canvas.save();
                canvas.concat(l4dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
