package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.AsyncTask;
import java.util.ArrayList;
public final class hpf extends AsyncTask {
    public int a = 0;
    public final Paint b = new Paint(3);
    public final kpf c;

    public hpf(kpf kpfVar) {
        this.c = kpfVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Bitmap frameAtTime;
        kpf kpfVar = this.c;
        this.a = ((Integer[]) objArr)[0].intValue();
        Bitmap bitmap = null;
        if (!isCancelled()) {
            try {
                frameAtTime = kpfVar.T.getFrameAtTime(kpfVar.a0 * this.a * 1000, 2);
            } catch (Exception e) {
                e = e;
            }
            try {
                if (!isCancelled()) {
                    if (frameAtTime != null) {
                        Bitmap createBitmap = Bitmap.createBitmap(kpfVar.b0, kpfVar.c0, frameAtTime.getConfig());
                        Canvas canvas = new Canvas(createBitmap);
                        float max = Math.max(kpfVar.b0 / frameAtTime.getWidth(), kpfVar.c0 / frameAtTime.getHeight());
                        int width = (int) (frameAtTime.getWidth() * max);
                        int height = (int) (frameAtTime.getHeight() * max);
                        Rect rect = new Rect(0, 0, frameAtTime.getWidth(), frameAtTime.getHeight());
                        int i = kpfVar.b0;
                        int i2 = kpfVar.c0;
                        canvas.drawBitmap(frameAtTime, rect, new Rect((i - width) / 2, (i2 - height) / 2, (i + width) / 2, (i2 + height) / 2), this.b);
                        frameAtTime.recycle();
                        return createBitmap;
                    }
                    return frameAtTime;
                }
            } catch (Exception e2) {
                e = e2;
                bitmap = frameAtTime;
                qe4.g(e, true);
                return bitmap;
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (!isCancelled()) {
            kpf kpfVar = this.c;
            ArrayList arrayList = kpfVar.V;
            ?? obj2 = new Object();
            obj2.a = bitmap;
            arrayList.add(obj2);
            kpfVar.invalidate();
            int i = this.a;
            if (i < kpfVar.d0) {
                kpfVar.i(i + 1);
            }
        }
    }
}
