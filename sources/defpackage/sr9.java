package defpackage;

import android.net.Uri;
import java.net.URL;
public final class sr9 {
    public final tt a;
    public final k23 b;

    public sr9(tt ttVar, k23 k23Var) {
        ttVar.getClass();
        k23Var.getClass();
        this.a = ttVar;
        this.b = k23Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        tt ttVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(ttVar.a).appendPath("settings");
        tl tlVar = ttVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", tlVar.c).appendQueryParameter("display_version", tlVar.b).build().toString());
    }
}
