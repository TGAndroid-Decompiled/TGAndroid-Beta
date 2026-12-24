package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class cnf {
    public static myd k;
    public static final lzd l;
    public final String a;
    public final String b;
    public final qmf c;
    public final pua d;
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
        l = new lzd(objArr);
    }

    public cnf(Context context, pua puaVar, qmf qmfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = rp2.a(context);
        this.d = puaVar;
        this.c = qmfVar;
        qof.C0();
        this.g = "play-services-mlkit-image-labeling";
        cq6.Q();
        this.e = cq6.V(new no7(this, (byte) 7));
        cq6.Q();
        puaVar.getClass();
        this.f = cq6.V(new kgf(puaVar, (byte) 2));
        lzd lzdVar = l;
        if (lzdVar.containsKey("play-services-mlkit-image-labeling")) {
            i = xv3.d(context, (String) lzdVar.get("play-services-mlkit-image-labeling"), false);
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
        return z96.c.a(this.g);
    }

    public final boolean c(gcf gcfVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(gcfVar) == null || j - ((Long) hashMap.get(gcfVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
