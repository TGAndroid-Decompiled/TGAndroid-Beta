package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class ir5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public ir5(int i, Bitmap bitmap) {
        vye.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        vye.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static ir5 a(int i, Bitmap bitmap) {
        t8f b;
        String a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ir5 ir5Var = new ir5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (n9f.class) {
            b = n9f.b(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        ite iteVar = ite.INPUT_IMAGE_CONSTRUCTION;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(iteVar) != null && elapsedRealtime3 - ((Long) hashMap.get(iteVar)).longValue() <= 30000) {
            return ir5Var;
        }
        hashMap.put(iteVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = bre.BITMAP;
        obj.b = cse.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.g = Integer.valueOf(i & Integer.MAX_VALUE);
        lse lseVar = new lse(obj);
        ewd ewdVar = new ewd((byte) 7);
        ewdVar.d = lseVar;
        qkc qkcVar = new qkc(ewdVar);
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = x36.c.a(b.g);
        }
        mqb.c(1, new xy1(b, qkcVar, a));
        return ir5Var;
    }
}
