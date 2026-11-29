package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class ik2 {
    public static final ap j = new ap("ClearcutLogger.API", new mt5((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final hfe f;
    public final tb4 g;
    public final dee h;
    public final off i;

    public ik2(Context context) {
        ?? z15Var = new z15(context, j, (xo) null, new dmf((byte) 13));
        dee deeVar = dee.a;
        off offVar = new off(context);
        this.e = -1;
        hfe hfeVar = hfe.DEFAULT;
        this.f = hfeVar;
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
        this.g = z15Var;
        this.h = deeVar;
        this.f = hfeVar;
        this.i = offVar;
    }
}
