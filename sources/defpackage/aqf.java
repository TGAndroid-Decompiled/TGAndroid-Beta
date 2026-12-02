package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class aqf {
    public static fpd k;
    public static final xpd l;
    public final String a;
    public final String b;
    public final vpf c;
    public final apa d;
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
        l = new xpd(objArr);
    }

    public aqf(Context context, apa apaVar, vpf vpfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = xo2.a(context);
        this.d = apaVar;
        this.c = vpfVar;
        kqf.T();
        this.g = "subject-segmentation";
        if9.I0();
        this.e = if9.O0(new yk7(this, (byte) 9));
        if9.I0();
        apaVar.getClass();
        this.f = if9.O0(new r8f(apaVar, (byte) 4));
        xpd xpdVar = l;
        if (xpdVar.containsKey("subject-segmentation")) {
            i = xu3.d(context, (String) xpdVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(ypf ypfVar, ygf ygfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(ygfVar, elapsedRealtime)) {
            return;
        }
        this.i.put(ygfVar, Long.valueOf(elapsedRealtime));
        utb.c(1, new de1(this, ypfVar.zza(), ygfVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return s66.c.a(this.g);
    }

    public final boolean d(ygf ygfVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(ygfVar) == null || j - ((Long) hashMap.get(ygfVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
