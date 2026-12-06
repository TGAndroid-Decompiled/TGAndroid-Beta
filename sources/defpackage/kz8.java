package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class kz8 {
    public Bitmap a;
    public Bitmap b;
    public int k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public float p;
    public final Paint c = new Paint(2);
    public final Paint d = new Paint(2);
    public final RectF e = new RectF();
    public final Matrix f = new Matrix();
    public final Matrix g = new Matrix();
    public final m35 h = new m35();
    public final float[] i = new float[7];
    public final int[] j = new int[3];
    public final RectF q = new RectF();
    public final kt4 r = new kt4(this, (byte) 29);

    public final void a(Canvas canvas, float f) {
        Bitmap bitmap = this.a;
        if (bitmap != null && f > 0.0f) {
            float f2 = (-this.p) / 2.0f;
            float width = (bitmap.getWidth() - 0.5f) * this.p;
            float height = (this.a.getHeight() - 0.5f) * this.p;
            RectF rectF = this.e;
            rectF.set(f2, f2, width, height);
            int round = Math.round(Math.min(1.0f, f) * 255.0f);
            Paint paint = this.c;
            paint.setAlpha(round);
            canvas.drawBitmap(this.a, (Rect) null, rectF, paint);
        }
    }
}
