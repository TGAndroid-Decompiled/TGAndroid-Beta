package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class ksf {
    public static n6g j;
    public static final d9g k;
    public final String a;
    public final String b;
    public final bsf c;
    public final f1b d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new d9g(objArr);
    }

    public ksf(Context context, f1b f1bVar, bsf bsfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = yr2.a(context);
        this.d = f1bVar;
        this.c = bsfVar;
        ntf.N1();
        this.g = "vision-common";
        bw6.b0();
        this.e = bw6.g0(new au7(this, (byte) 6));
        bw6.b0();
        f1bVar.getClass();
        this.f = bw6.g0(new mof(f1bVar, (byte) 1));
        d9g d9gVar = k;
        if (d9gVar.containsKey("vision-common")) {
            i = pz3.d(context, (String) d9gVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
