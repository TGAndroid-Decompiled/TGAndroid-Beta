package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.AsyncTask;
import java.util.ArrayList;
public final class o3d extends AsyncTask {
    public int a = 0;
    public final Paint b = new Paint(3);
    public final r3d c;

    public o3d(r3d r3dVar) {
        this.c = r3dVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Bitmap frameAtTime;
        r3d r3dVar = this.c;
        this.a = ((Integer[]) objArr)[0].intValue();
        Bitmap bitmap = null;
        if (!isCancelled()) {
            try {
                frameAtTime = r3dVar.T.getFrameAtTime(r3dVar.a0 * this.a * 1000, 2);
            } catch (Exception e) {
                e = e;
            }
            try {
                if (!isCancelled()) {
                    if (frameAtTime != null) {
                        Bitmap createBitmap = Bitmap.createBitmap(r3dVar.b0, r3dVar.c0, frameAtTime.getConfig());
                        Canvas canvas = new Canvas(createBitmap);
                        float max = Math.max(r3dVar.b0 / frameAtTime.getWidth(), r3dVar.c0 / frameAtTime.getHeight());
                        int width = (int) (frameAtTime.getWidth() * max);
                        int height = (int) (frameAtTime.getHeight() * max);
                        Rect rect = new Rect(0, 0, frameAtTime.getWidth(), frameAtTime.getHeight());
                        int i = r3dVar.b0;
                        int i2 = r3dVar.c0;
                        canvas.drawBitmap(frameAtTime, rect, new Rect((i - width) / 2, (i2 - height) / 2, (i + width) / 2, (i2 + height) / 2), this.b);
                        frameAtTime.recycle();
                        return createBitmap;
                    }
                    return frameAtTime;
                }
            } catch (Exception e2) {
                e = e2;
                bitmap = frameAtTime;
                tk4.g(e, true);
                return bitmap;
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (!isCancelled()) {
            r3d r3dVar = this.c;
            ArrayList arrayList = r3dVar.V;
            ?? obj2 = new Object();
            obj2.a = bitmap;
            arrayList.add(obj2);
            r3dVar.invalidate();
            int i = this.a;
            if (i < r3dVar.d0) {
                r3dVar.i(i + 1);
            }
        }
    }
}
