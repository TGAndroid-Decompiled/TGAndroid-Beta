package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class tn4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public tn4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = hnb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        ryh.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static tn4 a(Context context) {
        uk9 uk9Var = new uk9(context);
        String t0 = uk9Var.t0("google_app_id");
        if (TextUtils.isEmpty(t0)) {
            return null;
        }
        return new tn4(t0, uk9Var.t0("google_api_key"), uk9Var.t0("firebase_database_url"), uk9Var.t0("ga_trackingId"), uk9Var.t0("gcm_defaultSenderId"), uk9Var.t0("google_storage_bucket"), uk9Var.t0("recaptcha_site_key"), uk9Var.t0("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tn4)) {
            return false;
        }
        tn4 tn4Var = (tn4) obj;
        if (!Objects.equals(this.b, tn4Var.b) || !Objects.equals(this.a, tn4Var.a) || !Objects.equals(this.c, tn4Var.c) || !Objects.equals(this.d, tn4Var.d) || !Objects.equals(this.e, tn4Var.e) || !Objects.equals(this.f, tn4Var.f) || !Objects.equals(this.g, tn4Var.g) || !Objects.equals(this.h, tn4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        kf4 kf4Var = new kf4(this);
        kf4Var.r(this.b, "applicationId");
        kf4Var.r(this.a, "apiKey");
        kf4Var.r(this.c, "databaseUrl");
        kf4Var.r(this.e, "gcmSenderId");
        kf4Var.r(this.f, "storageBucket");
        kf4Var.r(this.g, "recaptchaSiteKey");
        kf4Var.r(this.h, "projectId");
        return kf4Var.toString();
    }
}
