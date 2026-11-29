package defpackage;

import android.net.Uri;
import java.net.URL;
public final class uc9 {
    public final ss a;
    public final sy2 b;

    public uc9(ss ssVar, sy2 sy2Var) {
        ssVar.getClass();
        sy2Var.getClass();
        this.a = ssVar;
        this.b = sy2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        ss ssVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(ssVar.a).appendPath("settings");
        yk ykVar = ssVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", ykVar.c).appendQueryParameter("display_version", ykVar.b).build().toString());
    }
}
