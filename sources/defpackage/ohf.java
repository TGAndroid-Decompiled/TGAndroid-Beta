package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class ohf {
    public static ysd k;
    public static final wtd l;
    public final String a;
    public final String b;
    public final chf c;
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
        l = new wtd(objArr);
    }

    public ohf(Context context, jra jraVar, chf chfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = hp2.a(context);
        this.d = jraVar;
        this.c = chfVar;
        cjf.B0();
        this.g = "play-services-mlkit-image-labeling";
        no6.P0();
        this.e = no6.U0(new im7(this, (byte) 7));
        no6.P0();
        jraVar.getClass();
        this.f = no6.U0(new waf(jraVar, (byte) 2));
        wtd wtdVar = l;
        if (wtdVar.containsKey("play-services-mlkit-image-labeling")) {
            i = fv3.d(context, (String) wtdVar.get("play-services-mlkit-image-labeling"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return m86.c.a(this.g);
    }

    public final boolean c(r6f r6fVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(r6fVar) == null || j - ((Long) hashMap.get(r6fVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
