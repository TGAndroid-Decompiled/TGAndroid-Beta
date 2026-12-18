package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class q16 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public q16(int i, Bitmap bitmap) {
        mif.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        mif.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static q16 a(int i, Bitmap bitmap) {
        grf a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        q16 q16Var = new q16(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (asf.class) {
            a = asf.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        vbf vbfVar = vbf.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(vbfVar) != null && elapsedRealtime3 - ((Long) hashMap.get(vbfVar)).longValue() <= 30000) {
            return q16Var;
        }
        hashMap.put(vbfVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = o9f.BITMAP;
        obj.b = paf.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        yaf yafVar = new yaf(obj);
        r2e r2eVar = new r2e((byte) 14);
        r2eVar.d = yafVar;
        iga igaVar = new iga(r2eVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = re6.c.a(a.g);
        }
        mke.a(1, new z02(a, igaVar, a2));
        return q16Var;
    }
}
