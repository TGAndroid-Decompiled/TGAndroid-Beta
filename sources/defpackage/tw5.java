package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class tw5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public tw5(int i, Bitmap bitmap) {
        l7f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        l7f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static tw5 a(int i, Bitmap bitmap) {
        xgf b;
        String a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        tw5 tw5Var = new tw5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (shf.class) {
            b = shf.b(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        m1f m1fVar = m1f.INPUT_IMAGE_CONSTRUCTION;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(m1fVar) != null && elapsedRealtime3 - ((Long) hashMap.get(m1fVar)).longValue() <= 30000) {
            return tw5Var;
        }
        hashMap.put(m1fVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = fze.BITMAP;
        obj.b = g0f.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        p0f p0fVar = new p0f(obj);
        byd bydVar = new byd((byte) 10);
        bydVar.d = p0fVar;
        sgc sgcVar = new sgc(bydVar);
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = l96.c.a(b.g);
        }
        l4c.c(1, new b02(b, sgcVar, a));
        return tw5Var;
    }
}
