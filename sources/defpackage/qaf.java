package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class qaf {
    public static puf j;
    public static final bjd k;
    public final String a;
    public final String b;
    public final w9f c;
    public final hqa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new bjd(objArr);
    }

    public qaf(Context context, hqa hqaVar, w9f w9fVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = yo2.a(context);
        this.d = hqaVar;
        this.c = w9fVar;
        fcf.n();
        this.g = str;
        ng9.H0();
        this.e = ng9.N0(new jl7(this, (byte) 5));
        ng9.H0();
        hqaVar.getClass();
        this.f = ng9.N0(new faf(hqaVar, (byte) 0));
        bjd bjdVar = k;
        if (bjdVar.containsKey(str)) {
            i = zu3.d(context, (String) bjdVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
