package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class nec extends us2 {
    public final byte d;

    public nec(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override
    public final void B(Canvas canvas, q3d q3dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = q3dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(q3dVar.a);
                canvas.save();
                canvas.concat(q3dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, q3dVar.c(), q3dVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(q3dVar.b());
                paint2.setAlpha(q3dVar.a);
                canvas.drawRect(q3dVar.b, paint2);
                b(canvas, q3dVar.c(), q3dVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(q3dVar.j);
                paint3.setAlpha(q3dVar.a);
                canvas.drawRect(q3dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(q3dVar.e());
                Bitmap bitmap = q3dVar.k;
                paint4.setAlpha(q3dVar.a);
                canvas.save();
                canvas.concat(q3dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
