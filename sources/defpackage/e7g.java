package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class e7g {
    public static l6e k;
    public static final d7e l;
    public final String a;
    public final String b;
    public final z6g c;
    public final f2b d;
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
        l = new d7e(objArr);
    }

    public e7g(Context context, f2b f2bVar, z6g z6gVar) {
        int i;
        this.a = context.getPackageName();
        this.b = as2.a(context);
        this.d = f2bVar;
        this.c = z6gVar;
        o7g.a();
        this.g = "subject-segmentation";
        ew6.b0();
        this.e = ew6.g0(new ou7(this, (byte) 9));
        ew6.b0();
        f2bVar.getClass();
        this.f = ew6.g0(new vpf(f2bVar, (byte) 4));
        d7e d7eVar = l;
        if (d7eVar.containsKey("subject-segmentation")) {
            i = rz3.d(context, (String) d7eVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(c7g c7gVar, dyf dyfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(dyfVar, elapsedRealtime)) {
            return;
        }
        this.i.put(dyfVar, Long.valueOf(elapsedRealtime));
        ide.a(1, new ig1(this, c7gVar.zza(), dyfVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return ag6.c.a(this.g);
    }

    public final boolean d(dyf dyfVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(dyfVar) == null || j - ((Long) hashMap.get(dyfVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
