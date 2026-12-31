package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class hhi {
    public static wsg k;
    public static final vtg l;
    public final String a;
    public final String b;
    public final vgi c;
    public final yla d;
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
        l = new vtg(objArr);
    }

    public hhi(Context context, yla ylaVar, vgi vgiVar) {
        int i;
        this.a = context.getPackageName();
        this.b = qn2.a(context);
        this.d = ylaVar;
        this.c = vgiVar;
        wii.p();
        this.g = "play-services-mlkit-image-labeling";
        tm6.A();
        this.e = tm6.E(new gk7(this, (byte) 7));
        tm6.A();
        ylaVar.getClass();
        this.f = tm6.E(new rai(ylaVar, (byte) 2));
        vtg vtgVar = l;
        if (vtgVar.containsKey("play-services-mlkit-image-labeling")) {
            i = vu3.d(context, (String) vtgVar.get("play-services-mlkit-image-labeling"), false);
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
        return j66.c.a(this.g);
    }

    public final boolean c(m6i m6iVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(m6iVar) == null || j - ((Long) hashMap.get(m6iVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
