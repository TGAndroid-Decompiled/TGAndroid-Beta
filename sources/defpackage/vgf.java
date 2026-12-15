package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class vgf {
    public static avf j;
    public static final qxf k;
    public final String a;
    public final String b;
    public final mgf c;
    public final vsa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new qxf(objArr);
    }

    public vgf(Context context, vsa vsaVar, mgf mgfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = vsaVar;
        this.c = mgfVar;
        yhf.M3();
        this.g = "vision-common";
        xi9.O();
        this.e = xi9.T(new in7(this, (byte) 6));
        xi9.O();
        vsaVar.getClass();
        this.f = xi9.T(new ycf(vsaVar, (byte) 1));
        qxf qxfVar = k;
        if (qxfVar.containsKey("vision-common")) {
            i = vv3.d(context, (String) qxfVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
