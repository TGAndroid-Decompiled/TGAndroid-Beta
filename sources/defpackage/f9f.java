package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class f9f {
    public static jnf j;
    public static final zpf k;
    public final String a;
    public final String b;
    public final w8f c;
    public final fma d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new zpf(objArr);
    }

    public f9f(Context context, fma fmaVar, w8f w8fVar) {
        int i;
        this.a = context.getPackageName();
        this.b = oo2.a(context);
        this.d = fmaVar;
        this.c = w8fVar;
        iaf.O3();
        this.g = "vision-common";
        rk6.q();
        this.e = rk6.F(new xi7(this, (byte) 6));
        rk6.q();
        fmaVar.getClass();
        this.f = rk6.F(new i5f(fmaVar, (byte) 1));
        zpf zpfVar = k;
        if (zpfVar.containsKey("vision-common")) {
            i = eu3.d(context, (String) zpfVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
