package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class kj2 {
    public static final zn j = new zn("ClearcutLogger.API", new ut5((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final nge f;
    public final sb4 g;
    public final jfe h;
    public final ugf i;

    public kj2(Context context) {
        ?? y15Var = new y15(context, j, (wn) null, new jnf((byte) 13));
        jfe jfeVar = jfe.a;
        ugf ugfVar = new ugf(context);
        this.e = -1;
        nge ngeVar = nge.DEFAULT;
        this.f = ngeVar;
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
        this.g = y15Var;
        this.h = jfeVar;
        this.f = ngeVar;
        this.i = ugfVar;
    }
}
