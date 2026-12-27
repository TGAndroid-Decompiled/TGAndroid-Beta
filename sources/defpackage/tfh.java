package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class tfh {
    public static frf k;
    public static final esf l;
    public final String a;
    public final String b;
    public final hfh c;
    public final x1b d;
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
        l = new esf(objArr);
    }

    public tfh(Context context, x1b x1bVar, hfh hfhVar) {
        int i;
        this.a = context.getPackageName();
        this.b = sr2.a(context);
        this.d = x1bVar;
        this.c = hfhVar;
        ihh.V3();
        this.g = "play-services-mlkit-image-labeling";
        xv6.G();
        this.e = xv6.K(new ku7(this, (byte) 7));
        xv6.G();
        x1bVar.getClass();
        this.f = xv6.K(new b9h(x1bVar, (byte) 2));
        esf esfVar = l;
        if (esfVar.containsKey("play-services-mlkit-image-labeling")) {
            i = lz3.d(context, (String) esfVar.get("play-services-mlkit-image-labeling"), false);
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
        return sf6.c.a(this.g);
    }

    public final boolean c(y4h y4hVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(y4hVar) == null || j - ((Long) hashMap.get(y4hVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
