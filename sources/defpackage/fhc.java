package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class fhc extends kt2 {
    public final byte d;

    public fhc(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override
    public final void H(Canvas canvas, i6d i6dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = i6dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(i6dVar.a);
                canvas.save();
                canvas.concat(i6dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, i6dVar.c(), i6dVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(i6dVar.b());
                paint2.setAlpha(i6dVar.a);
                canvas.drawRect(i6dVar.b, paint2);
                b(canvas, i6dVar.c(), i6dVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(i6dVar.j);
                paint3.setAlpha(i6dVar.a);
                canvas.drawRect(i6dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(i6dVar.e());
                Bitmap bitmap = i6dVar.k;
                paint4.setAlpha(i6dVar.a);
                canvas.save();
                canvas.concat(i6dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
