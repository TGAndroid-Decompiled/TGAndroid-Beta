package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class gec extends qs2 {
    public final byte d;

    public gec(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override
    public final void D(Canvas canvas, j3d j3dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = j3dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(j3dVar.a);
                canvas.save();
                canvas.concat(j3dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, j3dVar.c(), j3dVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(j3dVar.b());
                paint2.setAlpha(j3dVar.a);
                canvas.drawRect(j3dVar.b, paint2);
                b(canvas, j3dVar.c(), j3dVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(j3dVar.j);
                paint3.setAlpha(j3dVar.a);
                canvas.drawRect(j3dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(j3dVar.e());
                Bitmap bitmap = j3dVar.k;
                paint4.setAlpha(j3dVar.a);
                canvas.save();
                canvas.concat(j3dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
