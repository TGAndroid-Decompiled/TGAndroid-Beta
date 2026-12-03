package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class ncf {
    public static rqf j;
    public static final htf k;
    public final String a;
    public final String b;
    public final ecf c;
    public final apa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new htf(objArr);
    }

    public ncf(Context context, apa apaVar, ecf ecfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = yo2.a(context);
        this.d = apaVar;
        this.c = ecfVar;
        qdf.O3();
        this.g = "vision-common";
        if9.I0();
        this.e = if9.O0(new yk7(this, (byte) 6));
        if9.I0();
        apaVar.getClass();
        this.f = if9.O0(new q8f(apaVar, (byte) 1));
        htf htfVar = k;
        if (htfVar.containsKey("vision-common")) {
            i = yu3.d(context, (String) htfVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
