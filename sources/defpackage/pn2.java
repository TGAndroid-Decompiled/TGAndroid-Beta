package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class pn2 {
    public static final bq j = new bq("ClearcutLogger.API", new k46((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final mye f;
    public final fj4 g;
    public final mqf h;
    public final syf i;

    public pn2(Context context) {
        ?? yb5Var = new yb5(context, j, (yp) null, new fo2((byte) 14));
        mqf mqfVar = mqf.c;
        syf syfVar = new syf(context);
        this.e = -1;
        mye myeVar = mye.DEFAULT;
        this.f = myeVar;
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
        this.g = yb5Var;
        this.h = mqfVar;
        this.f = myeVar;
        this.i = syfVar;
    }
}
