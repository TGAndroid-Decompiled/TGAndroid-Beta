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
        x1f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        x1f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static it5 a(int i, Bitmap bitmap) {
        obf a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        it5 it5Var = new it5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (icf.class) {
            a = icf.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        ewe eweVar = ewe.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(eweVar) != null && elapsedRealtime3 - ((Long) hashMap.get(eweVar)).longValue() <= 30000) {
            return it5Var;
        }
        hashMap.put(eweVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = xte.BITMAP;
        obj.b = yue.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        hve hveVar = new hve(obj);
        nxd nxdVar = new nxd((byte) 8);
        nxdVar.d = hveVar;
        qob qobVar = new qob(nxdVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = x56.c.a(a.g);
        }
        psb.c(1, new jz1(a, qobVar, a2));
        return it5Var;
    }
}
