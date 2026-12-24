package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class fx5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public fx5(int i, Bitmap bitmap) {
        saf.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        saf.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static fx5 a(int i, Bitmap bitmap) {
        ikf a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        fx5 fx5Var = new fx5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (dlf.class) {
            a = dlf.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        x4f x4fVar = x4f.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(x4fVar) != null && elapsedRealtime3 - ((Long) hashMap.get(x4fVar)).longValue() <= 30000) {
            return fx5Var;
        }
        hashMap.put(x4fVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = p2f.BITMAP;
        obj.b = q3f.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        a4f a4fVar = new a4f(obj);
        b0e b0eVar = new b0e((byte) 11);
        b0eVar.d = a4fVar;
        zob zobVar = new zob(b0eVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = z96.c.a(a.g);
        }
        m0c.c(1, new uz1(a, zobVar, a2));
        return fx5Var;
    }
}
