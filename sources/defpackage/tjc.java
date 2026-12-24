package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class tjc extends it2 {
    public final byte d;

    public tjc(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override
    public final void D0(Canvas canvas, p9d p9dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = p9dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(p9dVar.a);
                canvas.save();
                canvas.concat(p9dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, p9dVar.c(), p9dVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(p9dVar.b());
                paint2.setAlpha(p9dVar.a);
                canvas.drawRect(p9dVar.b, paint2);
                b(canvas, p9dVar.c(), p9dVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(p9dVar.j);
                paint3.setAlpha(p9dVar.a);
                canvas.drawRect(p9dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(p9dVar.e());
                Bitmap bitmap = p9dVar.k;
                paint4.setAlpha(p9dVar.a);
                canvas.save();
                canvas.concat(p9dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
