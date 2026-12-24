package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class ll2 {
    public static final ap j = new ap("ClearcutLogger.API", new oy5((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final jqe f;
    public final ne4 g;
    public final gpe h;
    public final rqf i;

    public ll2(Context context) {
        ?? n65Var = new n65(context, j, (xo) null, new gxf((byte) 13));
        gpe gpeVar = gpe.a;
        rqf rqfVar = new rqf(context);
        this.e = -1;
        jqe jqeVar = jqe.DEFAULT;
        this.f = jqeVar;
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
        this.g = n65Var;
        this.h = gpeVar;
        this.f = jqeVar;
        this.i = rqfVar;
    }
}
