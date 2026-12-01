package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class jt5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public jt5(int i, Bitmap bitmap) {
        w1f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        w1f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static jt5 a(int i, Bitmap bitmap) {
        nbf a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        jt5 jt5Var = new jt5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (hcf.class) {
            a = hcf.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        dwe dweVar = dwe.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(dweVar) != null && elapsedRealtime3 - ((Long) hashMap.get(dweVar)).longValue() <= 30000) {
            return jt5Var;
        }
        hashMap.put(dweVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = wte.BITMAP;
        obj.b = xue.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        gve gveVar = new gve(obj);
        mxd mxdVar = new mxd((byte) 8);
        mxdVar.d = gveVar;
        pob pobVar = new pob(mxdVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = y56.c.a(a.g);
        }
        nsb.c(1, new jz1(a, pobVar, a2));
        return jt5Var;
    }
}
