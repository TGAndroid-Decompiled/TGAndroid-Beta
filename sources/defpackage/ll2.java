package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class ll2 {
    public static final ap j = new ap("ClearcutLogger.API", new ay5((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final xme f;
    public final pe4 g;
    public final ule h;
    public final enf i;

    public ll2(Context context) {
        ?? c65Var = new c65(context, j, (xo) null, new utf((byte) 13));
        ule uleVar = ule.a;
        enf enfVar = new enf(context);
        this.e = -1;
        xme xmeVar = xme.DEFAULT;
        this.f = xmeVar;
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
        this.g = c65Var;
        this.h = uleVar;
        this.f = xmeVar;
        this.i = enfVar;
    }
}
