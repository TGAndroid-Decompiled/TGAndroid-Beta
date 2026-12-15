package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class ll2 {
    public static final ap j = new ap("ClearcutLogger.API", new yx5((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final nme f;
    public final ne4 g;
    public final kle h;
    public final umf i;

    public ll2(Context context) {
        ?? a65Var = new a65(context, j, (xo) null, new ktf((byte) 13));
        kle kleVar = kle.a;
        umf umfVar = new umf(context);
        this.e = -1;
        nme nmeVar = nme.DEFAULT;
        this.f = nmeVar;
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
        this.g = a65Var;
        this.h = kleVar;
        this.f = nmeVar;
        this.i = umfVar;
    }
}
