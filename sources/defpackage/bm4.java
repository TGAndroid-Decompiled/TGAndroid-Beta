package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class bm4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public bm4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = mkb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        n4f.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static bm4 a(Context context) {
        nm4 nm4Var = new nm4(context, (byte) 29);
        String p = nm4Var.p("google_app_id");
        if (TextUtils.isEmpty(p)) {
            return null;
        }
        return new bm4(p, nm4Var.p("google_api_key"), nm4Var.p("firebase_database_url"), nm4Var.p("ga_trackingId"), nm4Var.p("gcm_defaultSenderId"), nm4Var.p("google_storage_bucket"), nm4Var.p("recaptcha_site_key"), nm4Var.p("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bm4)) {
            return false;
        }
        bm4 bm4Var = (bm4) obj;
        if (!Objects.equals(this.b, bm4Var.b) || !Objects.equals(this.a, bm4Var.a) || !Objects.equals(this.c, bm4Var.c) || !Objects.equals(this.d, bm4Var.d) || !Objects.equals(this.e, bm4Var.e) || !Objects.equals(this.f, bm4Var.f) || !Objects.equals(this.g, bm4Var.g) || !Objects.equals(this.h, bm4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        cq4 cq4Var = new cq4(this);
        cq4Var.a(this.b, "applicationId");
        cq4Var.a(this.a, "apiKey");
        cq4Var.a(this.c, "databaseUrl");
        cq4Var.a(this.e, "gcmSenderId");
        cq4Var.a(this.f, "storageBucket");
        cq4Var.a(this.g, "recaptchaSiteKey");
        cq4Var.a(this.h, "projectId");
        return cq4Var.toString();
    }
}
