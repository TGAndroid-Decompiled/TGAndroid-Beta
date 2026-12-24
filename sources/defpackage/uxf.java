package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class uxf {
    public static zwd k;
    public static final rxd l;
    public final String a;
    public final String b;
    public final pxf c;
    public final pua d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        l = new rxd(objArr);
    }

    public uxf(Context context, pua puaVar, pxf pxfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = rp2.a(context);
        this.d = puaVar;
        this.c = pxfVar;
        eyf.V();
        this.g = "subject-segmentation";
        cq6.Q();
        this.e = cq6.V(new no7(this, (byte) 9));
        cq6.Q();
        puaVar.getClass();
        this.f = cq6.V(new kgf(puaVar, (byte) 4));
        rxd rxdVar = l;
        if (rxdVar.containsKey("subject-segmentation")) {
            i = xv3.d(context, (String) rxdVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(sxf sxfVar, rof rofVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(rofVar, elapsedRealtime)) {
            return;
        }
        this.i.put(rofVar, Long.valueOf(elapsedRealtime));
        m0c.c(1, new ne1(this, sxfVar.zza(), rofVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return z96.c.a(this.g);
    }

    public final boolean d(rof rofVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(rofVar) == null || j - ((Long) hashMap.get(rofVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
