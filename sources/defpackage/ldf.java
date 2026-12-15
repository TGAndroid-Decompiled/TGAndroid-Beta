package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class ldf {
    public static kxf j;
    public static final xld k;
    public final String a;
    public final String b;
    public final rcf c;
    public final wsa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new xld(objArr);
    }

    public ldf(Context context, wsa wsaVar, rcf rcfVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = wsaVar;
        this.c = rcfVar;
        aff.l();
        this.g = str;
        yi9.O();
        this.e = yi9.T(new jn7(this, (byte) 5));
        yi9.O();
        wsaVar.getClass();
        this.f = yi9.T(new adf(wsaVar, (byte) 0));
        xld xldVar = k;
        if (xldVar.containsKey(str)) {
            i = wv3.d(context, (String) xldVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
