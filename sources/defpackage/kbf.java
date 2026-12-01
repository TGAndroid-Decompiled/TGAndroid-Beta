package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class kbf {
    public static opf j;
    public static final esf k;
    public final String a;
    public final String b;
    public final bbf c;
    public final hoa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new esf(objArr);
    }

    public kbf(Context context, hoa hoaVar, bbf bbfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = ko2.a(context);
        this.d = hoaVar;
        this.c = bbfVar;
        ncf.O3();
        this.g = "vision-common";
        xl6.I0();
        this.e = xl6.O0(new ek7(this, (byte) 6));
        xl6.I0();
        hoaVar.getClass();
        this.f = xl6.O0(new n7f(hoaVar, (byte) 1));
        esf esfVar = k;
        if (esfVar.containsKey("vision-common")) {
            i = du3.d(context, (String) esfVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
