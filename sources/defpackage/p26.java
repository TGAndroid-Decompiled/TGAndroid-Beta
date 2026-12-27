package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class p26 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public p26(int i, Bitmap bitmap) {
        g4h.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        g4h.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static p26 a(int i, Bitmap bitmap) {
        zch b;
        String a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        p26 p26Var = new p26(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (tdh.class) {
            b = tdh.b(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        oxg oxgVar = oxg.INPUT_IMAGE_CONSTRUCTION;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(oxgVar) != null && elapsedRealtime3 - ((Long) hashMap.get(oxgVar)).longValue() <= 30000) {
            return p26Var;
        }
        hashMap.put(oxgVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = hvg.BITMAP;
        obj.b = iwg.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        rwg rwgVar = new rwg(obj);
        nof nofVar = new nof((byte) 14);
        nofVar.d = rwgVar;
        l8b l8bVar = new l8b(nofVar);
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = sf6.c.a(b.g);
        }
        kuf.a(1, new q12(b, l8bVar, a));
        return p26Var;
    }
}
