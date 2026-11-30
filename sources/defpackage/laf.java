package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class laf {
    public static pof j;
    public static final frf k;
    public final String a;
    public final String b;
    public final caf c;
    public final ena d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new frf(objArr);
    }

    public laf(Context context, ena enaVar, caf cafVar) {
        int i;
        this.a = context.getPackageName();
        this.b = sn2.a(context);
        this.d = enaVar;
        this.c = cafVar;
        obf.O3();
        this.g = "vision-common";
        al6.u();
        this.e = al6.F(new ej7(this, (byte) 6));
        al6.u();
        enaVar.getClass();
        this.f = al6.F(new o6f(enaVar, (byte) 1));
        frf frfVar = k;
        if (frfVar.containsKey("vision-common")) {
            i = jt3.d(context, (String) frfVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
