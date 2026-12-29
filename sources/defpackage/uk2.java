package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class uk2 {
    public static final mp j = new mp("ClearcutLogger.API", new sy5((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final ddh f;
    public final if4 g;
    public final d5i h;
    public final idi i;

    public uk2(Context context) {
        ?? u75Var = new u75(context, j, (jp) null, new ll2((byte) 14));
        d5i d5iVar = d5i.c;
        idi idiVar = new idi(context);
        this.e = -1;
        ddh ddhVar = ddh.DEFAULT;
        this.f = ddhVar;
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
        this.g = u75Var;
        this.h = d5iVar;
        this.f = ddhVar;
        this.i = idiVar;
    }
}
