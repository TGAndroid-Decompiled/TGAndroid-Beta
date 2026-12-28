package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.AsyncTask;
import java.util.ArrayList;
public final class hdf extends AsyncTask {
    public int a = 0;
    public final Paint b = new Paint(3);
    public final kdf c;

    public hdf(kdf kdfVar) {
        this.c = kdfVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Bitmap frameAtTime;
        kdf kdfVar = this.c;
        this.a = ((Integer[]) objArr)[0].intValue();
        Bitmap bitmap = null;
        if (!isCancelled()) {
            try {
                frameAtTime = kdfVar.T.getFrameAtTime(kdfVar.a0 * this.a * 1000, 2);
            } catch (Exception e) {
                e = e;
            }
            try {
                if (!isCancelled()) {
                    if (frameAtTime != null) {
                        Bitmap createBitmap = Bitmap.createBitmap(kdfVar.b0, kdfVar.c0, frameAtTime.getConfig());
                        Canvas canvas = new Canvas(createBitmap);
                        float max = Math.max(kdfVar.b0 / frameAtTime.getWidth(), kdfVar.c0 / frameAtTime.getHeight());
                        int width = (int) (frameAtTime.getWidth() * max);
                        int height = (int) (frameAtTime.getHeight() * max);
                        Rect rect = new Rect(0, 0, frameAtTime.getWidth(), frameAtTime.getHeight());
                        int i = kdfVar.b0;
                        int i2 = kdfVar.c0;
                        canvas.drawBitmap(frameAtTime, rect, new Rect((i - width) / 2, (i2 - height) / 2, (i + width) / 2, (i2 + height) / 2), this.b);
                        frameAtTime.recycle();
                        return createBitmap;
                    }
                    return frameAtTime;
                }
            } catch (Exception e2) {
                e = e2;
                bitmap = frameAtTime;
                tg4.g(e, true);
                return bitmap;
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (!isCancelled()) {
            kdf kdfVar = this.c;
            ArrayList arrayList = kdfVar.V;
            ?? obj2 = new Object();
            obj2.a = bitmap;
            arrayList.add(obj2);
            kdfVar.invalidate();
            int i = this.a;
            if (i < kdfVar.d0) {
                kdfVar.i(i + 1);
            }
        }
    }
}
