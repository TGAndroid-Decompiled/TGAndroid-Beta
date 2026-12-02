package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class ocf {
    public static sqf j;
    public static final itf k;
    public final String a;
    public final String b;
    public final fcf c;
    public final apa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new itf(objArr);
    }

    public ocf(Context context, apa apaVar, fcf fcfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = xo2.a(context);
        this.d = apaVar;
        this.c = fcfVar;
        rdf.O3();
        this.g = "vision-common";
        if9.I0();
        this.e = if9.O0(new yk7(this, (byte) 6));
        if9.I0();
        apaVar.getClass();
        this.f = if9.O0(new r8f(apaVar, (byte) 1));
        itf itfVar = k;
        if (itfVar.containsKey("vision-common")) {
            i = xu3.d(context, (String) itfVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
