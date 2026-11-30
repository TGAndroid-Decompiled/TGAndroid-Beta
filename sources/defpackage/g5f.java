package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class g5f {
    public static fpf j;
    public static final sdd k;
    public final String a;
    public final String b;
    public final n4f c;
    public final xla d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new sdd(objArr);
    }

    public g5f(Context context, xla xlaVar, n4f n4fVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = rn2.a(context);
        this.d = xlaVar;
        this.c = n4fVar;
        w6f.p();
        this.g = str;
        wj6.v();
        this.e = wj6.G(new bi7(this, (byte) 5));
        wj6.v();
        xlaVar.getClass();
        this.f = wj6.G(new w4f(xlaVar, (byte) 0));
        sdd sddVar = k;
        if (sddVar.containsKey(str)) {
            i = ft3.d(context, (String) sddVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
