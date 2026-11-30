package defpackage;

import android.net.Uri;
import java.net.URL;
public final class rd9 {
    public final sr a;
    public final xx2 b;

    public rd9(sr srVar, xx2 xx2Var) {
        srVar.getClass();
        xx2Var.getClass();
        this.a = srVar;
        this.b = xx2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        sr srVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(srVar.a).appendPath("settings");
        yj yjVar = srVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", yjVar.c).appendQueryParameter("display_version", yjVar.b).build().toString());
    }
}
