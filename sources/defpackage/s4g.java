package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class s4g {
    public static w3e k;
    public static final o4e l;
    public final String a;
    public final String b;
    public final n4g c;
    public final r0b d;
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
        l = new o4e(objArr);
    }

    public s4g(Context context, r0b r0bVar, n4g n4gVar) {
        int i;
        this.a = context.getPackageName();
        this.b = xq2.a(context);
        this.d = r0bVar;
        this.c = n4gVar;
        c5g.a();
        this.g = "subject-segmentation";
        uu6.c0();
        this.e = uu6.h0(new ct7(this, (byte) 9));
        uu6.c0();
        r0bVar.getClass();
        this.f = uu6.h0(new inf(r0bVar, (byte) 4));
        o4e o4eVar = l;
        if (o4eVar.containsKey("subject-segmentation")) {
            i = jy3.d(context, (String) o4eVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(q4g q4gVar, qvf qvfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(qvfVar, elapsedRealtime)) {
            return;
        }
        this.i.put(qvfVar, Long.valueOf(elapsedRealtime));
        mke.a(1, new if1(this, q4gVar.zza(), qvfVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return re6.c.a(this.g);
    }

    public final boolean d(qvf qvfVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(qvfVar) == null || j - ((Long) hashMap.get(qvfVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
