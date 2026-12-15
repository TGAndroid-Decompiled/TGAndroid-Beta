package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class sw5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public sw5(int i, Bitmap bitmap) {
        j7f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        j7f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static sw5 a(int i, Bitmap bitmap) {
        vgf b;
        String a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        sw5 sw5Var = new sw5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (qhf.class) {
            b = qhf.b(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        k1f k1fVar = k1f.INPUT_IMAGE_CONSTRUCTION;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(k1fVar) != null && elapsedRealtime3 - ((Long) hashMap.get(k1fVar)).longValue() <= 30000) {
            return sw5Var;
        }
        hashMap.put(k1fVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = dze.BITMAP;
        obj.b = e0f.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        n0f n0fVar = new n0f(obj);
        zxd zxdVar = new zxd((byte) 10);
        zxdVar.d = n0fVar;
        qgc qgcVar = new qgc(zxdVar);
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = k96.c.a(b.g);
        }
        j4c.c(1, new b02(b, qgcVar, a));
        return sw5Var;
    }
}
