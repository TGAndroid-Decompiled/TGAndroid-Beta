package defpackage;

import android.net.Uri;
import java.net.URL;
public final class kc9 {
    public final sr a;
    public final vx2 b;

    public kc9(sr srVar, vx2 vx2Var) {
        srVar.getClass();
        vx2Var.getClass();
        this.a = srVar;
        this.b = vx2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        sr srVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(srVar.a).appendPath("settings");
        xj xjVar = srVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", xjVar.c).appendQueryParameter("display_version", xjVar.b).build().toString());
    }
}
