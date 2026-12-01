package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class c8f {
    public static asf j;
    public static final ogd k;
    public final String a;
    public final String b;
    public final i7f c;
    public final loa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new ogd(objArr);
    }

    public c8f(Context context, loa loaVar, i7f i7fVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = ko2.a(context);
        this.d = loaVar;
        this.c = i7fVar;
        r9f.p();
        this.g = str;
        xl6.I0();
        this.e = xl6.O0(new fk7(this, (byte) 5));
        xl6.I0();
        loaVar.getClass();
        this.f = xl6.O0(new r7f(loaVar, (byte) 0));
        ogd ogdVar = k;
        if (ogdVar.containsKey(str)) {
            i = du3.d(context, (String) ogdVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
