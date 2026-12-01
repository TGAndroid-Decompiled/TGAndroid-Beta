package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class apf {
    public static fod k;
    public static final xod l;
    public final String a;
    public final String b;
    public final vof c;
    public final loa d;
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
        l = new xod(objArr);
    }

    public apf(Context context, loa loaVar, vof vofVar) {
        int i;
        this.a = context.getPackageName();
        this.b = ko2.a(context);
        this.d = loaVar;
        this.c = vofVar;
        kpf.T();
        this.g = "subject-segmentation";
        xl6.I0();
        this.e = xl6.O0(new fk7(this, (byte) 9));
        xl6.I0();
        loaVar.getClass();
        this.f = xl6.O0(new r7f(loaVar, (byte) 4));
        xod xodVar = l;
        if (xodVar.containsKey("subject-segmentation")) {
            i = du3.d(context, (String) xodVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(yof yofVar, yff yffVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(yffVar, elapsedRealtime)) {
            return;
        }
        this.i.put(yffVar, Long.valueOf(elapsedRealtime));
        psb.c(1, new rd1(this, yofVar.zza(), yffVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return x56.c.a(this.g);
    }

    public final boolean d(yff yffVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(yffVar) == null || j - ((Long) hashMap.get(yffVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
