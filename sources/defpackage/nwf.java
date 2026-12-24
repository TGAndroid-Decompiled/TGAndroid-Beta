package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class nwf {
    public static y7e k;
    public static final x8e l;
    public final String a;
    public final String b;
    public final bwf c;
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
        l = new x8e(objArr);
    }

    public nwf(Context context, f2b f2bVar, bwf bwfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = as2.a(context);
        this.d = f2bVar;
        this.c = bwfVar;
        cyf.V3();
        this.g = "play-services-mlkit-image-labeling";
        ew6.b0();
        this.e = ew6.g0(new ou7(this, (byte) 7));
        ew6.b0();
        f2bVar.getClass();
        this.f = ew6.g0(new vpf(f2bVar, (byte) 2));
        x8e x8eVar = l;
        if (x8eVar.containsKey("play-services-mlkit-image-labeling")) {
            i = rz3.d(context, (String) x8eVar.get("play-services-mlkit-image-labeling"), false);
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
        return ag6.c.a(this.g);
    }

    public final boolean c(slf slfVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(slfVar) == null || j - ((Long) hashMap.get(slfVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
