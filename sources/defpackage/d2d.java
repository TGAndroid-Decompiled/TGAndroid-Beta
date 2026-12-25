package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.AsyncTask;
import java.util.ArrayList;
public final class d2d extends AsyncTask {
    public int a = 0;
    public final Paint b = new Paint(3);
    public final g2d c;

    public d2d(g2d g2dVar) {
        this.c = g2dVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Bitmap frameAtTime;
        g2d g2dVar = this.c;
        this.a = ((Integer[]) objArr)[0].intValue();
        Bitmap bitmap = null;
        if (!isCancelled()) {
            try {
                frameAtTime = g2dVar.T.getFrameAtTime(g2dVar.a0 * this.a * 1000, 2);
            } catch (Exception e) {
                e = e;
            }
            try {
                if (!isCancelled()) {
                    if (frameAtTime != null) {
                        Bitmap createBitmap = Bitmap.createBitmap(g2dVar.b0, g2dVar.c0, frameAtTime.getConfig());
                        Canvas canvas = new Canvas(createBitmap);
                        float max = Math.max(g2dVar.b0 / frameAtTime.getWidth(), g2dVar.c0 / frameAtTime.getHeight());
                        int width = (int) (frameAtTime.getWidth() * max);
                        int height = (int) (frameAtTime.getHeight() * max);
                        Rect rect = new Rect(0, 0, frameAtTime.getWidth(), frameAtTime.getHeight());
                        int i = g2dVar.b0;
                        int i2 = g2dVar.c0;
                        canvas.drawBitmap(frameAtTime, rect, new Rect((i - width) / 2, (i2 - height) / 2, (i + width) / 2, (i2 + height) / 2), this.b);
                        frameAtTime.recycle();
                        return createBitmap;
                    }
                    return frameAtTime;
                }
            } catch (Exception e2) {
                e = e2;
                bitmap = frameAtTime;
                rk4.g(e, true);
                return bitmap;
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (!isCancelled()) {
            g2d g2dVar = this.c;
            ArrayList arrayList = g2dVar.V;
            ?? obj2 = new Object();
            obj2.a = bitmap;
            arrayList.add(obj2);
            g2dVar.invalidate();
            int i = this.a;
            if (i < g2dVar.d0) {
                g2dVar.i(i + 1);
            }
        }
    }
}
