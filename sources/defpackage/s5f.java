package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class s5f {
    public static rpf j;
    public static final eed k;
    public final String a;
    public final String b;
    public final z4f c;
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
        k = new eed(objArr);
    }

    public s5f(Context context, fma fmaVar, z4f z4fVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = oo2.a(context);
        this.d = fmaVar;
        this.c = z4fVar;
        i7f.o();
        this.g = str;
        rk6.q();
        this.e = rk6.F(new xi7(this, (byte) 5));
        rk6.q();
        fmaVar.getClass();
        this.f = rk6.F(new i5f(fmaVar, (byte) 0));
        eed eedVar = k;
        if (eedVar.containsKey(str)) {
            i = eu3.d(context, (String) eedVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
