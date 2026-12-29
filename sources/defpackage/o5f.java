package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class o5f extends ws2 {
    public final byte d;

    public o5f(byte b) {
        super((byte) 3);
        this.d = b;
    }

    @Override
    public final void Z(Canvas canvas, rwf rwfVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = rwfVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(rwfVar.a);
                canvas.save();
                canvas.concat(rwfVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, rwfVar.c(), rwfVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(rwfVar.b());
                paint2.setAlpha(rwfVar.a);
                canvas.drawRect(rwfVar.b, paint2);
                b(canvas, rwfVar.c(), rwfVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(rwfVar.j);
                paint3.setAlpha(rwfVar.a);
                canvas.drawRect(rwfVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(rwfVar.e());
                Bitmap bitmap = rwfVar.k;
                paint4.setAlpha(rwfVar.a);
                canvas.save();
                canvas.concat(rwfVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
