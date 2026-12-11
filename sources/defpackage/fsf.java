package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class fsf {
    public static krd k;
    public static final dsd l;
    public final String a;
    public final String b;
    public final asf c;
    public final jra d;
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
        l = new dsd(objArr);
    }

    public fsf(Context context, jra jraVar, asf asfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = hp2.a(context);
        this.d = jraVar;
        this.c = asfVar;
        psf.S();
        this.g = "subject-segmentation";
        no6.P0();
        this.e = no6.U0(new im7(this, (byte) 9));
        no6.P0();
        jraVar.getClass();
        this.f = no6.U0(new waf(jraVar, (byte) 4));
        dsd dsdVar = l;
        if (dsdVar.containsKey("subject-segmentation")) {
            i = fv3.d(context, (String) dsdVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(dsf dsfVar, djf djfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(djfVar, elapsedRealtime)) {
            return;
        }
        this.i.put(djfVar, Long.valueOf(elapsedRealtime));
        gwb.c(1, new ne1(this, dsfVar.zza(), djfVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return m86.c.a(this.g);
    }

    public final boolean d(djf djfVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(djfVar) == null || j - ((Long) hashMap.get(djfVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
