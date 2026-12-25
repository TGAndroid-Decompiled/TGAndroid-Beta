package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class v5g {
    public static c5e k;
    public static final u5e l;
    public final String a;
    public final String b;
    public final q5g c;
    public final f1b d;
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
        l = new u5e(objArr);
    }

    public v5g(Context context, f1b f1bVar, q5g q5gVar) {
        int i;
        this.a = context.getPackageName();
        this.b = yr2.a(context);
        this.d = f1bVar;
        this.c = q5gVar;
        f6g.a();
        this.g = "subject-segmentation";
        bw6.b0();
        this.e = bw6.g0(new au7(this, (byte) 9));
        bw6.b0();
        f1bVar.getClass();
        this.f = bw6.g0(new mof(f1bVar, (byte) 4));
        u5e u5eVar = l;
        if (u5eVar.containsKey("subject-segmentation")) {
            i = pz3.d(context, (String) u5eVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(t5g t5gVar, uwf uwfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(uwfVar, elapsedRealtime)) {
            return;
        }
        this.i.put(uwfVar, Long.valueOf(elapsedRealtime));
        u9e.a(1, new gg1(this, t5gVar.zza(), uwfVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return xf6.c.a(this.g);
    }

    public final boolean d(uwf uwfVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(uwfVar) == null || j - ((Long) hashMap.get(uwfVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
