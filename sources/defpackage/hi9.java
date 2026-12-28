package defpackage;

import android.net.Uri;
import java.net.URL;
public final class hi9 {
    public final dt a;
    public final hz2 b;

    public hi9(dt dtVar, hz2 hz2Var) {
        dtVar.getClass();
        hz2Var.getClass();
        this.a = dtVar;
        this.b = hz2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        dt dtVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(dtVar.a).appendPath("settings");
        el elVar = dtVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", elVar.c).appendQueryParameter("display_version", elVar.b).build().toString());
    }
}
