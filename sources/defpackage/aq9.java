package defpackage;

import android.net.Uri;
import java.net.URL;
public final class aq9 {
    public final ss a;
    public final i13 b;

    public aq9(ss ssVar, i13 i13Var) {
        ssVar.getClass();
        i13Var.getClass();
        this.a = ssVar;
        this.b = i13Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        ss ssVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(ssVar.a).appendPath("settings");
        tk tkVar = ssVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", tkVar.c).appendQueryParameter("display_version", tkVar.b).build().toString());
    }
}
