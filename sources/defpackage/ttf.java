package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class ttf {
    public static w7g j;
    public static final mag k;
    public final String a;
    public final String b;
    public final ktf c;
    public final f2b d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new mag(objArr);
    }

    public ttf(Context context, f2b f2bVar, ktf ktfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = as2.a(context);
        this.d = f2bVar;
        this.c = ktfVar;
        wuf.N1();
        this.g = "vision-common";
        ew6.b0();
        this.e = ew6.g0(new ou7(this, (byte) 6));
        ew6.b0();
        f2bVar.getClass();
        this.f = ew6.g0(new vpf(f2bVar, (byte) 1));
        mag magVar = k;
        if (magVar.containsKey("vision-common")) {
            i = rz3.d(context, (String) magVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
