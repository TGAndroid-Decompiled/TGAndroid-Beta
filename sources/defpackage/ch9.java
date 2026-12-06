package defpackage;

import android.net.Uri;
import java.net.URL;
public final class ch9 {
    public final ks a;
    public final oz2 b;

    public ch9(ks ksVar, oz2 oz2Var) {
        ksVar.getClass();
        oz2Var.getClass();
        this.a = ksVar;
        this.b = oz2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        ks ksVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(ksVar.a).appendPath("settings");
        mk mkVar = ksVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", mkVar.c).appendQueryParameter("display_version", mkVar.b).build().toString());
    }
}
