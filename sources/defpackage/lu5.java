package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class lu5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public lu5(int i, Bitmap bitmap) {
        n4f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        n4f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static lu5 a(int i, Bitmap bitmap) {
        cef a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        lu5 lu5Var = new lu5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (xef.class) {
            a = xef.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        sye syeVar = sye.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(syeVar) != null && elapsedRealtime3 - ((Long) hashMap.get(syeVar)).longValue() <= 30000) {
            return lu5Var;
        }
        hashMap.put(syeVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = lwe.BITMAP;
        obj.b = mxe.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        vxe vxeVar = new vxe(obj);
        c0e c0eVar = new c0e((byte) 8);
        c0eVar.d = vxeVar;
        dkb dkbVar = new dkb(c0eVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = c76.c.a(a.g);
        }
        wub.c(1, new wz1(a, dkbVar, a2));
        return lu5Var;
    }
}
