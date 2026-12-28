package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class uzh {
    public static sji j;
    public static final n8g k;
    public final String a;
    public final String b;
    public final bzh c;
    public final zqa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new n8g(objArr);
    }

    public uzh(Context context, zqa zqaVar, bzh bzhVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = dp2.a(context);
        this.d = zqaVar;
        this.c = bzhVar;
        k1i.l();
        this.g = str;
        pp6.w();
        this.e = pp6.F(new hn7(this, (byte) 5));
        pp6.w();
        zqaVar.getClass();
        this.f = pp6.F(new kzh(zqaVar, (byte) 0));
        n8g n8gVar = k;
        if (n8gVar.containsKey(str)) {
            i = kw3.d(context, (String) n8gVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
