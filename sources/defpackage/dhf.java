package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class dhf {
    public static msd k;
    public static final ktd l;
    public final String a;
    public final String b;
    public final rgf c;
    public final uqa d;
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
        l = new ktd(objArr);
    }

    public dhf(Context context, uqa uqaVar, rgf rgfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = cp2.a(context);
        this.d = uqaVar;
        this.c = rgfVar;
        rif.C0();
        this.g = "play-services-mlkit-image-labeling";
        in6.u0();
        this.e = in6.G0(new pl7(this, (byte) 7));
        in6.u0();
        uqaVar.getClass();
        this.f = in6.G0(new laf(uqaVar, (byte) 2));
        ktd ktdVar = l;
        if (ktdVar.containsKey("play-services-mlkit-image-labeling")) {
            i = dv3.d(context, (String) ktdVar.get("play-services-mlkit-image-labeling"), false);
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
        return h76.c.a(this.g);
    }

    public final boolean c(g6f g6fVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(g6fVar) == null || j - ((Long) hashMap.get(g6fVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
