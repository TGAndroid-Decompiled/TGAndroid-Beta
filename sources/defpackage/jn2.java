package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class jn2 {
    public static final zp j = new zp("ClearcutLogger.API", new f46((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final bjg f;
    public final aj4 g;
    public final bbh h;
    public final hjh i;

    public jn2(Context context) {
        ?? vb5Var = new vb5(context, j, (wp) null, new zn2((byte) 14));
        bbh bbhVar = bbh.c;
        hjh hjhVar = new hjh(context);
        this.e = -1;
        bjg bjgVar = bjg.DEFAULT;
        this.f = bjgVar;
        this.a = context;
        this.b = context.getPackageName();
        int i = 0;
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            Log.wtf("ClearcutLogger", "This can't happen.", e);
        }
        this.c = i;
        this.e = -1;
        this.d = "VISION";
        this.g = vb5Var;
        this.h = bbhVar;
        this.f = bjgVar;
        this.i = hjhVar;
    }
}
