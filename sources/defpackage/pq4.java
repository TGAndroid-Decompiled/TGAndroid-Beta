package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class pq4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public pq4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = bvb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        mif.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static pq4 a(Context context) {
        hsa hsaVar = new hsa(context);
        String c = hsaVar.c("google_app_id");
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        return new pq4(c, hsaVar.c("google_api_key"), hsaVar.c("firebase_database_url"), hsaVar.c("ga_trackingId"), hsaVar.c("gcm_defaultSenderId"), hsaVar.c("google_storage_bucket"), hsaVar.c("recaptcha_site_key"), hsaVar.c("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pq4)) {
            return false;
        }
        pq4 pq4Var = (pq4) obj;
        if (!Objects.equals(this.b, pq4Var.b) || !Objects.equals(this.a, pq4Var.a) || !Objects.equals(this.c, pq4Var.c) || !Objects.equals(this.d, pq4Var.d) || !Objects.equals(this.e, pq4Var.e) || !Objects.equals(this.f, pq4Var.f) || !Objects.equals(this.g, pq4Var.g) || !Objects.equals(this.h, pq4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        lu4 lu4Var = new lu4(this);
        lu4Var.f(this.b, "applicationId");
        lu4Var.f(this.a, "apiKey");
        lu4Var.f(this.c, "databaseUrl");
        lu4Var.f(this.e, "gcmSenderId");
        lu4Var.f(this.f, "storageBucket");
        lu4Var.f(this.g, "recaptchaSiteKey");
        lu4Var.f(this.h, "projectId");
        return lu4Var.toString();
    }
}
