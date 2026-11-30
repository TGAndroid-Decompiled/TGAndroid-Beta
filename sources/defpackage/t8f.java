package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class t8f {
    public static xmf j;
    public static final npf k;
    public final String a;
    public final String b;
    public final k8f c;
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
        k = new npf(objArr);
    }

    public t8f(Context context, xla xlaVar, k8f k8fVar) {
        int i;
        this.a = context.getPackageName();
        this.b = rn2.a(context);
        this.d = xlaVar;
        this.c = k8fVar;
        w9f.O3();
        this.g = "vision-common";
        wj6.v();
        this.e = wj6.G(new bi7(this, (byte) 6));
        wj6.v();
        xlaVar.getClass();
        this.f = wj6.G(new w4f(xlaVar, (byte) 1));
        npf npfVar = k;
        if (npfVar.containsKey("vision-common")) {
            i = ft3.d(context, (String) npfVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
