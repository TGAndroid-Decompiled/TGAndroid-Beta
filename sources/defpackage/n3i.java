package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class n3i {
    public static mni j;
    public static final hcg k;
    public final String a;
    public final String b;
    public final u2i c;
    public final ssa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new hcg(objArr);
    }

    public n3i(Context context, ssa ssaVar, u2i u2iVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = ep2.a(context);
        this.d = ssaVar;
        this.c = u2iVar;
        d5i.l();
        this.g = str;
        kq6.w();
        this.e = kq6.F(new mo7(this, (byte) 5));
        kq6.w();
        ssaVar.getClass();
        this.f = kq6.F(new d3i(ssaVar, (byte) 0));
        hcg hcgVar = k;
        if (hcgVar.containsKey(str)) {
            i = lw3.d(context, (String) hcgVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
