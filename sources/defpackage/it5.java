package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class it5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public it5(int i, Bitmap bitmap) {
        t1f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        t1f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static it5 a(int i, Bitmap bitmap) {
        kbf a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        it5 it5Var = new it5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (ecf.class) {
            a = ecf.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        awe aweVar = awe.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(aweVar) != null && elapsedRealtime3 - ((Long) hashMap.get(aweVar)).longValue() <= 30000) {
            return it5Var;
        }
        hashMap.put(aweVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = tte.BITMAP;
        obj.b = uue.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        dve dveVar = new dve(obj);
        jxd jxdVar = new jxd((byte) 8);
        jxdVar.d = dveVar;
        mob mobVar = new mob(jxdVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = x56.c.a(a.g);
        }
        ksb.c(1, new jz1(a, mobVar, a2));
        return it5Var;
    }
}
