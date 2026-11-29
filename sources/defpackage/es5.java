package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class es5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public es5(int i, Bitmap bitmap) {
        hze.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        hze.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static es5 a(int i, Bitmap bitmap) {
        f9f b;
        String a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        es5 es5Var = new es5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (z9f.class) {
            b = z9f.b(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        ute uteVar = ute.INPUT_IMAGE_CONSTRUCTION;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(uteVar) != null && elapsedRealtime3 - ((Long) hashMap.get(uteVar)).longValue() <= 30000) {
            return es5Var;
        }
        hashMap.put(uteVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = nre.BITMAP;
        obj.b = ose.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.g = Integer.valueOf(i & Integer.MAX_VALUE);
        xse xseVar = new xse(obj);
        dvd dvdVar = new dvd((byte) 8);
        dvdVar.d = xseVar;
        nmb nmbVar = new nmb(dvdVar);
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = s46.c.a(b.g);
        }
        yqb.c(1, new uz1(b, nmbVar, a));
        return es5Var;
    }
}
