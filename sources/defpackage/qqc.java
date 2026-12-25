package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class qqc extends qv2 {
    public final byte d;

    public qqc(byte b) {
        super((byte) 3);
        this.d = b;
    }

    @Override
    public final void t0(Canvas canvas, vhd vhdVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = vhdVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(vhdVar.a);
                canvas.save();
                canvas.concat(vhdVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, vhdVar.c(), vhdVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(vhdVar.b());
                paint2.setAlpha(vhdVar.a);
                canvas.drawRect(vhdVar.b, paint2);
                b(canvas, vhdVar.c(), vhdVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(vhdVar.j);
                paint3.setAlpha(vhdVar.a);
                canvas.drawRect(vhdVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(vhdVar.e());
                Bitmap bitmap = vhdVar.k;
                paint4.setAlpha(vhdVar.a);
                canvas.save();
                canvas.concat(vhdVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
