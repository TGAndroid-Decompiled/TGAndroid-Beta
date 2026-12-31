package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class udf extends gr2 {
    public final byte d;

    public udf(byte b) {
        super((byte) 3);
        this.d = b;
    }

    @Override
    public final void o0(Canvas canvas, l4g l4gVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = l4gVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(l4gVar.a);
                canvas.save();
                canvas.concat(l4gVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, l4gVar.c(), l4gVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(l4gVar.b());
                paint2.setAlpha(l4gVar.a);
                canvas.drawRect(l4gVar.b, paint2);
                b(canvas, l4gVar.c(), l4gVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(l4gVar.j);
                paint3.setAlpha(l4gVar.a);
                canvas.drawRect(l4gVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(l4gVar.e());
                Bitmap bitmap = l4gVar.k;
                paint4.setAlpha(l4gVar.a);
                canvas.save();
                canvas.concat(l4gVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
