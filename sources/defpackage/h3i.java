package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class h3i {
    public static khi j;
    public static final aki k;
    public final String a;
    public final String b;
    public final y2i c;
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
        k = new aki(objArr);
    }

    public h3i(Context context, zqa zqaVar, y2i y2iVar) {
        int i;
        this.a = context.getPackageName();
        this.b = dp2.a(context);
        this.d = zqaVar;
        this.c = y2iVar;
        k4i.k();
        this.g = "vision-common";
        pp6.w();
        this.e = pp6.F(new hn7(this, (byte) 6));
        pp6.w();
        zqaVar.getClass();
        this.f = pp6.F(new kzh(zqaVar, (byte) 1));
        aki akiVar = k;
        if (akiVar.containsKey("vision-common")) {
            i = kw3.d(context, (String) akiVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
