package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class eef {
    public static opd k;
    public static final mqd l;
    public final String a;
    public final String b;
    public final tdf c;
    public final hoa d;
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
        l = new mqd(objArr);
    }

    public eef(Context context, hoa hoaVar, tdf tdfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = ko2.a(context);
        this.d = hoaVar;
        this.c = tdfVar;
        tff.B0();
        this.g = "play-services-mlkit-image-labeling";
        xl6.I0();
        this.e = xl6.O0(new ek7(this, (byte) 7));
        xl6.I0();
        hoaVar.getClass();
        this.f = xl6.O0(new n7f(hoaVar, (byte) 2));
        mqd mqdVar = l;
        if (mqdVar.containsKey("play-services-mlkit-image-labeling")) {
            i = du3.d(context, (String) mqdVar.get("play-services-mlkit-image-labeling"), false);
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
        return x56.c.a(this.g);
    }

    public final boolean c(k3f k3fVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(k3fVar) == null || j - ((Long) hashMap.get(k3fVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
