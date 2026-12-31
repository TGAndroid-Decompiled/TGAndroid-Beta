package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class gl4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public gl4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = yfb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        z6i.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static gl4 a(Context context) {
        k49 k49Var = new k49(context, (byte) 13);
        String y = k49Var.y("google_app_id");
        if (TextUtils.isEmpty(y)) {
            return null;
        }
        return new gl4(y, k49Var.y("google_api_key"), k49Var.y("firebase_database_url"), k49Var.y("ga_trackingId"), k49Var.y("gcm_defaultSenderId"), k49Var.y("google_storage_bucket"), k49Var.y("recaptcha_site_key"), k49Var.y("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gl4)) {
            return false;
        }
        gl4 gl4Var = (gl4) obj;
        if (!Objects.equals(this.b, gl4Var.b) || !Objects.equals(this.a, gl4Var.a) || !Objects.equals(this.c, gl4Var.c) || !Objects.equals(this.d, gl4Var.d) || !Objects.equals(this.e, gl4Var.e) || !Objects.equals(this.f, gl4Var.f) || !Objects.equals(this.g, gl4Var.g) || !Objects.equals(this.h, gl4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        nw3 nw3Var = new nw3(this);
        nw3Var.j(this.b, "applicationId");
        nw3Var.j(this.a, "apiKey");
        nw3Var.j(this.c, "databaseUrl");
        nw3Var.j(this.e, "gcmSenderId");
        nw3Var.j(this.f, "storageBucket");
        nw3Var.j(this.g, "recaptchaSiteKey");
        nw3Var.j(this.h, "projectId");
        return nw3Var.toString();
    }
}
