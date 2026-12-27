package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class dbe extends kv2 {
    public final byte d;

    public dbe(byte b) {
        super((byte) 3);
        this.d = b;
    }

    @Override
    public final void j0(Canvas canvas, m2f m2fVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = m2fVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(m2fVar.a);
                canvas.save();
                canvas.concat(m2fVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, m2fVar.c(), m2fVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(m2fVar.b());
                paint2.setAlpha(m2fVar.a);
                canvas.drawRect(m2fVar.b, paint2);
                b(canvas, m2fVar.c(), m2fVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(m2fVar.j);
                paint3.setAlpha(m2fVar.a);
                canvas.drawRect(m2fVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(m2fVar.e());
                Bitmap bitmap = m2fVar.k;
                paint4.setAlpha(m2fVar.a);
                canvas.save();
                canvas.concat(m2fVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
