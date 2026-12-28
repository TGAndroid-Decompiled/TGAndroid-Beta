package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class tk2 {
    public static final mp j = new mp("ClearcutLogger.API", new ry5((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final j9h f;
    public final hf4 g;
    public final k1i h;
    public final p9i i;

    public tk2(Context context) {
        ?? t75Var = new t75(context, j, (jp) null, new kl2((byte) 14));
        k1i k1iVar = k1i.c;
        p9i p9iVar = new p9i(context);
        this.e = -1;
        j9h j9hVar = j9h.DEFAULT;
        this.f = j9hVar;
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
        this.g = t75Var;
        this.h = k1iVar;
        this.f = j9hVar;
        this.i = p9iVar;
    }
}
