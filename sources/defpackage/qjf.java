package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class qjf {
    public static zud k;
    public static final xvd l;
    public final String a;
    public final String b;
    public final ejf c;
    public final vsa d;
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
        l = new xvd(objArr);
    }

    public qjf(Context context, vsa vsaVar, ejf ejfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = vsaVar;
        this.c = ejfVar;
        elf.p0();
        this.g = "play-services-mlkit-image-labeling";
        xi9.O();
        this.e = xi9.T(new in7(this, (byte) 7));
        xi9.O();
        vsaVar.getClass();
        this.f = xi9.T(new ycf(vsaVar, (byte) 2));
        xvd xvdVar = l;
        if (xvdVar.containsKey("play-services-mlkit-image-labeling")) {
            i = vv3.d(context, (String) xvdVar.get("play-services-mlkit-image-labeling"), false);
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
        return k96.c.a(this.g);
    }

    public final boolean c(u8f u8fVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(u8fVar) == null || j - ((Long) hashMap.get(u8fVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
