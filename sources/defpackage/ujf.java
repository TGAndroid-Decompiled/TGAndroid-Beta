package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class ujf {
    public static dvd k;
    public static final bwd l;
    public final String a;
    public final String b;
    public final ijf c;
    public final ysa d;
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
        l = new bwd(objArr);
    }

    public ujf(Context context, ysa ysaVar, ijf ijfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = ysaVar;
        this.c = ijfVar;
        ilf.p0();
        this.g = "play-services-mlkit-image-labeling";
        aj9.O();
        this.e = aj9.T(new ln7(this, (byte) 7));
        aj9.O();
        ysaVar.getClass();
        this.f = aj9.T(new cdf(ysaVar, (byte) 2));
        bwd bwdVar = l;
        if (bwdVar.containsKey("play-services-mlkit-image-labeling")) {
            i = wv3.d(context, (String) bwdVar.get("play-services-mlkit-image-labeling"), false);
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
        return n96.c.a(this.g);
    }

    public final boolean c(y8f y8fVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(y8fVar) == null || j - ((Long) hashMap.get(y8fVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
