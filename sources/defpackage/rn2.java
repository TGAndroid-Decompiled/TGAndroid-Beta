package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class rn2 {
    public static final bq j = new bq("ClearcutLogger.API", new n46((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final vze f;
    public final hj4 g;
    public final vrf h;
    public final b0g i;

    public rn2(Context context) {
        ?? bc5Var = new bc5(context, j, (yp) null, new ho2((byte) 14));
        vrf vrfVar = vrf.c;
        b0g b0gVar = new b0g(context);
        this.e = -1;
        vze vzeVar = vze.DEFAULT;
        this.f = vzeVar;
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
        this.g = bc5Var;
        this.h = vrfVar;
        this.f = vzeVar;
        this.i = b0gVar;
    }
}
