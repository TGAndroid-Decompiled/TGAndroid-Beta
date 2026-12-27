package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class lqh {
    public static spf k;
    public static final kqf l;
    public final String a;
    public final String b;
    public final gqh c;
    public final x1b d;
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
        l = new kqf(objArr);
    }

    public lqh(Context context, x1b x1bVar, gqh gqhVar) {
        int i;
        this.a = context.getPackageName();
        this.b = sr2.a(context);
        this.d = x1bVar;
        this.c = gqhVar;
        vqh.e();
        this.g = "subject-segmentation";
        xv6.G();
        this.e = xv6.K(new ku7(this, (byte) 9));
        xv6.G();
        x1bVar.getClass();
        this.f = xv6.K(new b9h(x1bVar, (byte) 4));
        kqf kqfVar = l;
        if (kqfVar.containsKey("subject-segmentation")) {
            i = lz3.d(context, (String) kqfVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(jqh jqhVar, jhh jhhVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(jhhVar, elapsedRealtime)) {
            return;
        }
        this.i.put(jhhVar, Long.valueOf(elapsedRealtime));
        kuf.a(1, new cg1(this, jqhVar.zza(), jhhVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return sf6.c.a(this.g);
    }

    public final boolean d(jhh jhhVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(jhhVar) == null || j - ((Long) hashMap.get(jhhVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
