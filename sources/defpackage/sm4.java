package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class sm4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public sm4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = ipb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        raf.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static sm4 a(Context context) {
        fn4 fn4Var = new fn4(context, (byte) 29);
        String r = fn4Var.r("google_app_id");
        if (TextUtils.isEmpty(r)) {
            return null;
        }
        return new sm4(r, fn4Var.r("google_api_key"), fn4Var.r("firebase_database_url"), fn4Var.r("ga_trackingId"), fn4Var.r("gcm_defaultSenderId"), fn4Var.r("google_storage_bucket"), fn4Var.r("recaptcha_site_key"), fn4Var.r("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sm4)) {
            return false;
        }
        sm4 sm4Var = (sm4) obj;
        if (!Objects.equals(this.b, sm4Var.b) || !Objects.equals(this.a, sm4Var.a) || !Objects.equals(this.c, sm4Var.c) || !Objects.equals(this.d, sm4Var.d) || !Objects.equals(this.e, sm4Var.e) || !Objects.equals(this.f, sm4Var.f) || !Objects.equals(this.g, sm4Var.g) || !Objects.equals(this.h, sm4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        xq4 xq4Var = new xq4(this);
        xq4Var.l(this.b, "applicationId");
        xq4Var.l(this.a, "apiKey");
        xq4Var.l(this.c, "databaseUrl");
        xq4Var.l(this.e, "gcmSenderId");
        xq4Var.l(this.f, "storageBucket");
        xq4Var.l(this.g, "recaptchaSiteKey");
        xq4Var.l(this.h, "projectId");
        return xq4Var.toString();
    }
}
