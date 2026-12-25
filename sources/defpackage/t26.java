package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class t26 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public t26(int i, Bitmap bitmap) {
        rjf.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        rjf.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static t26 a(int i, Bitmap bitmap) {
        ksf a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        t26 t26Var = new t26(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (etf.class) {
            a = etf.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        zcf zcfVar = zcf.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(zcfVar) != null && elapsedRealtime3 - ((Long) hashMap.get(zcfVar)).longValue() <= 30000) {
            return t26Var;
        }
        hashMap.put(zcfVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = saf.BITMAP;
        obj.b = tbf.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        ccf ccfVar = new ccf(obj);
        x3e x3eVar = new x3e((byte) 14);
        x3eVar.d = ccfVar;
        t7b t7bVar = new t7b(x3eVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = xf6.c.a(a.g);
        }
        u9e.a(1, new v12(a, t7bVar, a2));
        return t26Var;
    }
}
