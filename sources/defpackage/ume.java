package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.AsyncTask;
import java.util.ArrayList;
public final class ume extends AsyncTask {
    public int a = 0;
    public final Paint b = new Paint(3);
    public final xme c;

    public ume(xme xmeVar) {
        this.c = xmeVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Bitmap frameAtTime;
        xme xmeVar = this.c;
        this.a = ((Integer[]) objArr)[0].intValue();
        Bitmap bitmap = null;
        if (!isCancelled()) {
            try {
                frameAtTime = xmeVar.T.getFrameAtTime(xmeVar.a0 * this.a * 1000, 2);
            } catch (Exception e) {
                e = e;
            }
            try {
                if (!isCancelled()) {
                    if (frameAtTime != null) {
                        Bitmap createBitmap = Bitmap.createBitmap(xmeVar.b0, xmeVar.c0, frameAtTime.getConfig());
                        Canvas canvas = new Canvas(createBitmap);
                        float max = Math.max(xmeVar.b0 / frameAtTime.getWidth(), xmeVar.c0 / frameAtTime.getHeight());
                        int width = (int) (frameAtTime.getWidth() * max);
                        int height = (int) (frameAtTime.getHeight() * max);
                        Rect rect = new Rect(0, 0, frameAtTime.getWidth(), frameAtTime.getHeight());
                        int i = xmeVar.b0;
                        int i2 = xmeVar.c0;
                        canvas.drawBitmap(frameAtTime, rect, new Rect((i - width) / 2, (i2 - height) / 2, (i + width) / 2, (i2 + height) / 2), this.b);
                        frameAtTime.recycle();
                        return createBitmap;
                    }
                    return frameAtTime;
                }
            } catch (Exception e2) {
                e = e2;
                bitmap = frameAtTime;
                mk4.g(e, true);
                return bitmap;
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (!isCancelled()) {
            xme xmeVar = this.c;
            ArrayList arrayList = xmeVar.V;
            ?? obj2 = new Object();
            obj2.a = bitmap;
            arrayList.add(obj2);
            xmeVar.invalidate();
            int i = this.a;
            if (i < xmeVar.d0) {
                xmeVar.i(i + 1);
            }
        }
    }
}
