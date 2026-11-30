package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class ms5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public ms5(int i, Bitmap bitmap) {
        r0f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        r0f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static ms5 a(int i, Bitmap bitmap) {
        laf b;
        String a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ms5 ms5Var = new ms5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (fbf.class) {
            b = fbf.b(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        bve bveVar = bve.INPUT_IMAGE_CONSTRUCTION;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(bveVar) != null && elapsedRealtime3 - ((Long) hashMap.get(bveVar)).longValue() <= 30000) {
            return ms5Var;
        }
        hashMap.put(bveVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = use.BITMAP;
        obj.b = vte.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        eue eueVar = new eue(obj);
        jwd jwdVar = new jwd((byte) 8);
        jwdVar.d = eueVar;
        ylc ylcVar = new ylc(jwdVar);
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = a56.c.a(b.g);
        }
        irb.c(1, new xy1(b, ylcVar, a));
        return ms5Var;
    }
}
