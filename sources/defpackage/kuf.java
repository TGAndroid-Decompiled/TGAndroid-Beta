package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class kuf {
    public static otd k;
    public static final gud l;
    public final String a;
    public final String b;
    public final fuf c;
    public final wsa d;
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
        l = new gud(objArr);
    }

    public kuf(Context context, wsa wsaVar, fuf fufVar) {
        int i;
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = wsaVar;
        this.c = fufVar;
        uuf.S();
        this.g = "subject-segmentation";
        yi9.O();
        this.e = yi9.T(new jn7(this, (byte) 9));
        yi9.O();
        wsaVar.getClass();
        this.f = yi9.T(new adf(wsaVar, (byte) 4));
        gud gudVar = l;
        if (gudVar.containsKey("subject-segmentation")) {
            i = wv3.d(context, (String) gudVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(iuf iufVar, hlf hlfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(hlfVar, elapsedRealtime)) {
            return;
        }
        this.i.put(hlfVar, Long.valueOf(elapsedRealtime));
        l4c.c(1, new re1(this, iufVar.zza(), hlfVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return l96.c.a(this.g);
    }

    public final boolean d(hlf hlfVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(hlfVar) == null || j - ((Long) hashMap.get(hlfVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
