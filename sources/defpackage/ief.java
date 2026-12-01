package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class ief {
    public static spd k;
    public static final qqd l;
    public final String a;
    public final String b;
    public final xdf c;
    public final loa d;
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
        l = new qqd(objArr);
    }

    public ief(Context context, loa loaVar, xdf xdfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = ko2.a(context);
        this.d = loaVar;
        this.c = xdfVar;
        xff.B0();
        this.g = "play-services-mlkit-image-labeling";
        xl6.I0();
        this.e = xl6.O0(new fk7(this, (byte) 7));
        xl6.I0();
        loaVar.getClass();
        this.f = xl6.O0(new r7f(loaVar, (byte) 2));
        qqd qqdVar = l;
        if (qqdVar.containsKey("play-services-mlkit-image-labeling")) {
            i = du3.d(context, (String) qqdVar.get("play-services-mlkit-image-labeling"), false);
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

    public final boolean c(o3f o3fVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(o3fVar) == null || j - ((Long) hashMap.get(o3fVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
