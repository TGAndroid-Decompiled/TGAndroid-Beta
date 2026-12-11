package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class hbf {
    public static gvf j;
    public static final sjd k;
    public final String a;
    public final String b;
    public final maf c;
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
        k = new sjd(objArr);
    }

    public hbf(Context context, jra jraVar, maf mafVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = hp2.a(context);
        this.d = jraVar;
        this.c = mafVar;
        wcf.o();
        this.g = str;
        no6.P0();
        this.e = no6.U0(new im7(this, (byte) 5));
        no6.P0();
        jraVar.getClass();
        this.f = no6.U0(new waf(jraVar, (byte) 0));
        sjd sjdVar = k;
        if (sjdVar.containsKey(str)) {
            i = fv3.d(context, (String) sjdVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
