package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class su5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public su5(int i, Bitmap bitmap) {
        r4f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        r4f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static su5 a(int i, Bitmap bitmap) {
        ief a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        su5 su5Var = new su5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (dff.class) {
            a = dff.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        wye wyeVar = wye.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(wyeVar) != null && elapsedRealtime3 - ((Long) hashMap.get(wyeVar)).longValue() <= 30000) {
            return su5Var;
        }
        hashMap.put(wyeVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = pwe.BITMAP;
        obj.b = qxe.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        zxe zxeVar = new zxe(obj);
        g0e g0eVar = new g0e((byte) 8);
        g0eVar.d = zxeVar;
        bec becVar = new bec(g0eVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = h76.c.a(a.g);
        }
        pvb.c(1, new b02(a, becVar, a2));
        return su5Var;
    }
}
