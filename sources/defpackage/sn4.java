package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class sn4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public sn4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = hlb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        dvh.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static sn4 a(Context context) {
        cj9 cj9Var = new cj9(context);
        String z0 = cj9Var.z0("google_app_id");
        if (TextUtils.isEmpty(z0)) {
            return null;
        }
        return new sn4(z0, cj9Var.z0("google_api_key"), cj9Var.z0("firebase_database_url"), cj9Var.z0("ga_trackingId"), cj9Var.z0("gcm_defaultSenderId"), cj9Var.z0("google_storage_bucket"), cj9Var.z0("recaptcha_site_key"), cj9Var.z0("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sn4)) {
            return false;
        }
        sn4 sn4Var = (sn4) obj;
        if (!Objects.equals(this.b, sn4Var.b) || !Objects.equals(this.a, sn4Var.a) || !Objects.equals(this.c, sn4Var.c) || !Objects.equals(this.d, sn4Var.d) || !Objects.equals(this.e, sn4Var.e) || !Objects.equals(this.f, sn4Var.f) || !Objects.equals(this.g, sn4Var.g) || !Objects.equals(this.h, sn4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        jf4 jf4Var = new jf4(this);
        jf4Var.r(this.b, "applicationId");
        jf4Var.r(this.a, "apiKey");
        jf4Var.r(this.c, "databaseUrl");
        jf4Var.r(this.e, "gcmSenderId");
        jf4Var.r(this.f, "storageBucket");
        jf4Var.r(this.g, "recaptchaSiteKey");
        jf4Var.r(this.h, "projectId");
        return jf4Var.toString();
    }
}
