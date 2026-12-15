package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class gjf {
    public static pud k;
    public static final nvd l;
    public final String a;
    public final String b;
    public final uif c;
    public final ssa d;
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
        l = new nvd(objArr);
    }

    public gjf(Context context, ssa ssaVar, uif uifVar) {
        int i;
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = ssaVar;
        this.c = uifVar;
        ukf.p0();
        this.g = "play-services-mlkit-image-labeling";
        ui9.O();
        this.e = ui9.T(new fn7(this, (byte) 7));
        ui9.O();
        ssaVar.getClass();
        this.f = ui9.T(new ocf(ssaVar, (byte) 2));
        nvd nvdVar = l;
        if (nvdVar.containsKey("play-services-mlkit-image-labeling")) {
            i = tv3.d(context, (String) nvdVar.get("play-services-mlkit-image-labeling"), false);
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
        return i96.c.a(this.g);
    }

    public final boolean c(k8f k8fVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(k8fVar) == null || j - ((Long) hashMap.get(k8fVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
