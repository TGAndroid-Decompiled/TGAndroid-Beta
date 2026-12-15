package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class ll2 {
    public static final ap j = new ap("ClearcutLogger.API", new by5((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final zme f;
    public final qe4 g;
    public final wle h;
    public final gnf i;

    public ll2(Context context) {
        ?? d65Var = new d65(context, j, (xo) null, new wtf((byte) 13));
        wle wleVar = wle.a;
        gnf gnfVar = new gnf(context);
        this.e = -1;
        zme zmeVar = zme.DEFAULT;
        this.f = zmeVar;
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
        this.g = d65Var;
        this.h = wleVar;
        this.f = zmeVar;
        this.i = gnfVar;
    }
}
