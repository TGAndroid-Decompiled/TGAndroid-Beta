package defpackage;

import android.net.Uri;
import java.net.URL;
public final class fi9 {
    public final qs a;
    public final tz2 b;

    public fi9(qs qsVar, tz2 tz2Var) {
        qsVar.getClass();
        tz2Var.getClass();
        this.a = qsVar;
        this.b = tz2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        qs qsVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(qsVar.a).appendPath("settings");
        sk skVar = qsVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", skVar.c).appendQueryParameter("display_version", skVar.b).build().toString());
    }
}
