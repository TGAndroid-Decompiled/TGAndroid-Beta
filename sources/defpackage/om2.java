package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class om2 {
    public static final bp j = new bp("ClearcutLogger.API", new g36((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final hxe f;
    public final di4 g;
    public final ipf h;
    public final oxf i;

    public om2(Context context) {
        ?? ta5Var = new ta5(context, j, (yo) null, new en2((byte) 14));
        ipf ipfVar = ipf.c;
        oxf oxfVar = new oxf(context);
        this.e = -1;
        hxe hxeVar = hxe.DEFAULT;
        this.f = hxeVar;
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
        this.g = ta5Var;
        this.h = ipfVar;
        this.f = hxeVar;
        this.i = oxfVar;
    }
}
