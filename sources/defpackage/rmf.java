package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class rmf {
    public static uld k;
    public static final mmd l;
    public final String a;
    public final String b;
    public final mmf c;
    public final fma d;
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
        l = new mmd(objArr);
    }

    public rmf(Context context, fma fmaVar, mmf mmfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = oo2.a(context);
        this.d = fmaVar;
        this.c = mmfVar;
        bnf.R();
        this.g = "subject-segmentation";
        rk6.q();
        this.e = rk6.F(new xi7(this, (byte) 9));
        rk6.q();
        fmaVar.getClass();
        this.f = rk6.F(new i5f(fmaVar, (byte) 4));
        mmd mmdVar = l;
        if (mmdVar.containsKey("subject-segmentation")) {
            i = eu3.d(context, (String) mmdVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(pmf pmfVar, pdf pdfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(pdfVar, elapsedRealtime)) {
            return;
        }
        this.i.put(pdfVar, Long.valueOf(elapsedRealtime));
        yqb.c(1, new ee1(this, pmfVar.zza(), pdfVar, c(), (byte) 4));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return s46.c.a(this.g);
    }

    public final boolean d(pdf pdfVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(pdfVar) == null || j - ((Long) hashMap.get(pdfVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
