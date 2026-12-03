package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class cu5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public cu5(int i, Bitmap bitmap) {
        u2f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        u2f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static cu5 a(int i, Bitmap bitmap) {
        ncf a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        cu5 cu5Var = new cu5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (hdf.class) {
            a = hdf.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        bxe bxeVar = bxe.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(bxeVar) != null && elapsedRealtime3 - ((Long) hashMap.get(bxeVar)).longValue() <= 30000) {
            return cu5Var;
        }
        hashMap.put(bxeVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = uue.BITMAP;
        obj.b = vve.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        ewe eweVar = new ewe(obj);
        myd mydVar = new myd((byte) 8);
        mydVar.d = eweVar;
        pib pibVar = new pib(mydVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = r66.c.a(a.g);
        }
        ttb.c(1, new wz1(a, pibVar, a2));
        return cu5Var;
    }
}
