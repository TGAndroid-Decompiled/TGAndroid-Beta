package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class tef {
    public static xsf j;
    public static final ovf k;
    public final String a;
    public final String b;
    public final kef c;
    public final jra d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new ovf(objArr);
    }

    public tef(Context context, jra jraVar, kef kefVar) {
        int i;
        this.a = context.getPackageName();
        this.b = hp2.a(context);
        this.d = jraVar;
        this.c = kefVar;
        wff.M3();
        this.g = "vision-common";
        no6.P0();
        this.e = no6.U0(new im7(this, (byte) 6));
        no6.P0();
        jraVar.getClass();
        this.f = no6.U0(new waf(jraVar, (byte) 1));
        ovf ovfVar = k;
        if (ovfVar.containsKey("vision-common")) {
            i = fv3.d(context, (String) ovfVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
