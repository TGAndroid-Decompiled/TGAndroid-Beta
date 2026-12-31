package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class nei {
    public static psi j;
    public static final fvi k;
    public final String a;
    public final String b;
    public final fei c;
    public final yla d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new fvi(objArr);
    }

    public nei(Context context, yla ylaVar, fei feiVar) {
        int i;
        this.a = context.getPackageName();
        this.b = qn2.a(context);
        this.d = ylaVar;
        this.c = feiVar;
        rfi.k();
        this.g = "vision-common";
        tm6.A();
        this.e = tm6.E(new gk7(this, (byte) 6));
        tm6.A();
        ylaVar.getClass();
        this.f = tm6.E(new rai(ylaVar, (byte) 1));
        fvi fviVar = k;
        if (fviVar.containsKey("vision-common")) {
            i = vu3.d(context, (String) fviVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
