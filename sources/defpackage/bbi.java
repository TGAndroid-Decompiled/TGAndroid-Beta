package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class bbi {
    public static xui j;
    public static final wjg k;
    public final String a;
    public final String b;
    public final iai c;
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
        k = new wjg(objArr);
    }

    public bbi(Context context, yla ylaVar, iai iaiVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = qn2.a(context);
        this.d = ylaVar;
        this.c = iaiVar;
        qci.l();
        this.g = str;
        tm6.A();
        this.e = tm6.E(new gk7(this, (byte) 5));
        tm6.A();
        ylaVar.getClass();
        this.f = tm6.E(new rai(ylaVar, (byte) 0));
        wjg wjgVar = k;
        if (wjgVar.containsKey(str)) {
            i = vu3.d(context, (String) wjgVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
