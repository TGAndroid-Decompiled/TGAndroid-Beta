package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class rt5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public rt5(int i, Bitmap bitmap) {
        z6i.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        z6i.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static rt5 a(int i, Bitmap bitmap) {
        nei b;
        String a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        rt5 rt5Var = new rt5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (ifi.class) {
            b = ifi.b(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        dzh dzhVar = dzh.INPUT_IMAGE_CONSTRUCTION;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(dzhVar) != null && elapsedRealtime3 - ((Long) hashMap.get(dzhVar)).longValue() <= 30000) {
            return rt5Var;
        }
        hashMap.put(dzhVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = wwh.BITMAP;
        obj.b = xxh.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        gyh gyhVar = new gyh(obj);
        qqf qqfVar = new qqf((byte) 23);
        qqfVar.d = gyhVar;
        ?? obj2 = new Object();
        obj2.b = new Object();
        obj2.a = qqfVar;
        rfi.k();
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = j66.c.a(b.g);
        }
        emg.a(1, new ty1(b, obj2, a));
        return rt5Var;
    }
}
