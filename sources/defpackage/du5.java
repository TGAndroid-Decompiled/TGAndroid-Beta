package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class du5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public du5(int i, Bitmap bitmap) {
        v2f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        v2f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static du5 a(int i, Bitmap bitmap) {
        ocf a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        du5 du5Var = new du5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (idf.class) {
            a = idf.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        cxe cxeVar = cxe.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(cxeVar) != null && elapsedRealtime3 - ((Long) hashMap.get(cxeVar)).longValue() <= 30000) {
            return du5Var;
        }
        hashMap.put(cxeVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = vue.BITMAP;
        obj.b = wve.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        fwe fweVar = new fwe(obj);
        nyd nydVar = new nyd((byte) 8);
        nydVar.d = fweVar;
        qib qibVar = new qib(nydVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = s66.c.a(a.g);
        }
        utb.c(1, new wz1(a, qibVar, a2));
        return du5Var;
    }
}
