package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class hef {
    public static rpd k;
    public static final pqd l;
    public final String a;
    public final String b;
    public final wdf c;
    public final koa d;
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
        l = new pqd(objArr);
    }

    public hef(Context context, koa koaVar, wdf wdfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = ko2.a(context);
        this.d = koaVar;
        this.c = wdfVar;
        wff.B0();
        this.g = "play-services-mlkit-image-labeling";
        yl6.I0();
        this.e = yl6.O0(new fk7(this, (byte) 7));
        yl6.I0();
        koaVar.getClass();
        this.f = yl6.O0(new q7f(koaVar, (byte) 2));
        pqd pqdVar = l;
        if (pqdVar.containsKey("play-services-mlkit-image-labeling")) {
            i = eu3.d(context, (String) pqdVar.get("play-services-mlkit-image-labeling"), false);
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
        return y56.c.a(this.g);
    }

    public final boolean c(n3f n3fVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(n3fVar) == null || j - ((Long) hashMap.get(n3fVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
