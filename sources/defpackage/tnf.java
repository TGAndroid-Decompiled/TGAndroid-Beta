package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class tnf {
    public static s7g j;
    public static final lwd k;
    public final String a;
    public final String b;
    public final zmf c;
    public final r0b d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new lwd(objArr);
    }

    public tnf(Context context, r0b r0bVar, zmf zmfVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = xq2.a(context);
        this.d = r0bVar;
        this.c = zmfVar;
        ipf.A4();
        this.g = str;
        uu6.c0();
        this.e = uu6.h0(new ct7(this, (byte) 5));
        uu6.c0();
        r0bVar.getClass();
        this.f = uu6.h0(new inf(r0bVar, (byte) 0));
        lwd lwdVar = k;
        if (lwdVar.containsKey(str)) {
            i = jy3.d(context, (String) lwdVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
