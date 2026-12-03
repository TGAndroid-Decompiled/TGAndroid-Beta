package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class b9f {
    public static zsf j;
    public static final mhd k;
    public final String a;
    public final String b;
    public final g8f c;
    public final zoa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new mhd(objArr);
    }

    public b9f(Context context, zoa zoaVar, g8f g8fVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = xo2.a(context);
        this.d = zoaVar;
        this.c = g8fVar;
        qaf.n();
        this.g = str;
        hf9.I0();
        this.e = hf9.O0(new xk7(this, (byte) 5));
        hf9.I0();
        zoaVar.getClass();
        this.f = hf9.O0(new q8f(zoaVar, (byte) 0));
        mhd mhdVar = k;
        if (mhdVar.containsKey(str)) {
            i = xu3.d(context, (String) mhdVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
