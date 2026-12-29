package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class bx5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public bx5(int i, Bitmap bitmap) {
        ryh.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        ryh.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static bx5 a(int i, Bitmap bitmap) {
        a7i a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        bx5 bx5Var = new bx5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (u7i.class) {
            a = u7i.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        prh prhVar = prh.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(prhVar) != null && elapsedRealtime3 - ((Long) hashMap.get(prhVar)).longValue() <= 30000) {
            return bx5Var;
        }
        hashMap.put(prhVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = iph.BITMAP;
        obj.b = jqh.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        sqh sqhVar = new sqh(obj);
        sbg sbgVar = new sbg((byte) 18);
        sbgVar.d = sqhVar;
        ul9 ul9Var = new ul9(sbgVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = u96.c.a(a.g);
        }
        zkg.a(1, new wz1(a, ul9Var, a2));
        return bx5Var;
    }
}
