package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class m9h {
    public static lth j;
    public static final gif k;
    public final String a;
    public final String b;
    public final s8h c;
    public final x1b d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new gif(objArr);
    }

    public m9h(Context context, x1b x1bVar, s8h s8hVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = sr2.a(context);
        this.d = x1bVar;
        this.c = s8hVar;
        bbh.A4();
        this.g = str;
        xv6.G();
        this.e = xv6.K(new ku7(this, (byte) 5));
        xv6.G();
        x1bVar.getClass();
        this.f = xv6.K(new b9h(x1bVar, (byte) 0));
        gif gifVar = k;
        if (gifVar.containsKey(str)) {
            i = lz3.d(context, (String) gifVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
