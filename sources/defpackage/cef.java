package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class cef {
    public static gsf j;
    public static final xuf k;
    public final String a;
    public final String b;
    public final tdf c;
    public final hqa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new xuf(objArr);
    }

    public cef(Context context, hqa hqaVar, tdf tdfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = yo2.a(context);
        this.d = hqaVar;
        this.c = tdfVar;
        fff.O3();
        this.g = "vision-common";
        ng9.H0();
        this.e = ng9.N0(new jl7(this, (byte) 6));
        ng9.H0();
        hqaVar.getClass();
        this.f = ng9.N0(new faf(hqaVar, (byte) 1));
        xuf xufVar = k;
        if (xufVar.containsKey("vision-common")) {
            i = zu3.d(context, (String) xufVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
