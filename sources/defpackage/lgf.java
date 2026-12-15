package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class lgf {
    public static quf j;
    public static final gxf k;
    public final String a;
    public final String b;
    public final cgf c;
    public final ssa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new gxf(objArr);
    }

    public lgf(Context context, ssa ssaVar, cgf cgfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = ssaVar;
        this.c = cgfVar;
        ohf.M3();
        this.g = "vision-common";
        ui9.O();
        this.e = ui9.T(new fn7(this, (byte) 6));
        ui9.O();
        ssaVar.getClass();
        this.f = ui9.T(new ocf(ssaVar, (byte) 1));
        gxf gxfVar = k;
        if (gxfVar.containsKey("vision-common")) {
            i = tv3.d(context, (String) gxfVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
