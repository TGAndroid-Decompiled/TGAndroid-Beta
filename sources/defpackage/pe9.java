package defpackage;

import android.net.Uri;
import java.net.URL;
public final class pe9 {
    public final ft a;
    public final ux2 b;

    public pe9(ft ftVar, ux2 ux2Var) {
        ftVar.getClass();
        ux2Var.getClass();
        this.a = ftVar;
        this.b = ux2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        ft ftVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(ftVar.a).appendPath("settings");
        gl glVar = ftVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", glVar.c).appendQueryParameter("display_version", glVar.b).build().toString());
    }
}
