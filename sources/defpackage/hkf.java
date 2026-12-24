package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class hkf {
    public static myf j;
    public static final c1g k;
    public final String a;
    public final String b;
    public final yjf c;
    public final pua d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new c1g(objArr);
    }

    public hkf(Context context, pua puaVar, yjf yjfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = rp2.a(context);
        this.d = puaVar;
        this.c = yjfVar;
        klf.M3();
        this.g = "vision-common";
        cq6.Q();
        this.e = cq6.V(new no7(this, (byte) 6));
        cq6.Q();
        puaVar.getClass();
        this.f = cq6.V(new kgf(puaVar, (byte) 1));
        c1g c1gVar = k;
        if (c1gVar.containsKey("vision-common")) {
            i = xv3.d(context, (String) c1gVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
