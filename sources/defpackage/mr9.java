package defpackage;

import android.net.Uri;
import java.net.URL;
public final class mr9 {
    public final rt a;
    public final c23 b;

    public mr9(rt rtVar, c23 c23Var) {
        rtVar.getClass();
        c23Var.getClass();
        this.a = rtVar;
        this.b = c23Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        rt rtVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(rtVar.a).appendPath("settings");
        rl rlVar = rtVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", rlVar.c).appendQueryParameter("display_version", rlVar.b).build().toString());
    }
}
