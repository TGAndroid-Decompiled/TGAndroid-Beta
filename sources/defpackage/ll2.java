package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class ll2 {
    public static final ap j = new ap("ClearcutLogger.API", new dy5((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final bne f;
    public final qe4 g;
    public final yle h;
    public final inf i;

    public ll2(Context context) {
        ?? f65Var = new f65(context, j, (xo) null, new ytf((byte) 13));
        yle yleVar = yle.a;
        inf infVar = new inf(context);
        this.e = -1;
        bne bneVar = bne.DEFAULT;
        this.f = bneVar;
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
        this.g = f65Var;
        this.h = yleVar;
        this.f = bneVar;
        this.i = infVar;
    }
}
