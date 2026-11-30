package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class nbf {
    public static vmd k;
    public static final und l;
    public final String a;
    public final String b;
    public final bbf c;
    public final xla d;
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
        l = new und(objArr);
    }

    public nbf(Context context, xla xlaVar, bbf bbfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = rn2.a(context);
        this.d = xlaVar;
        this.c = bbfVar;
        cdf.D0();
        this.g = "play-services-mlkit-image-labeling";
        wj6.v();
        this.e = wj6.G(new bi7(this, (byte) 7));
        wj6.v();
        xlaVar.getClass();
        this.f = wj6.G(new w4f(xlaVar, (byte) 2));
        und undVar = l;
        if (undVar.containsKey("play-services-mlkit-image-labeling")) {
            i = ft3.d(context, (String) undVar.get("play-services-mlkit-image-labeling"), false);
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
        return x36.c.a(this.g);
    }

    public final boolean c(s0f s0fVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(s0fVar) == null || j - ((Long) hashMap.get(s0fVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
