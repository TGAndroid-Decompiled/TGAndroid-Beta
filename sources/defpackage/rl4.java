package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class rl4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public rl4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = zib.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        v2f.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static rl4 a(Context context) {
        em4 em4Var = new em4(context, (byte) 29);
        String p = em4Var.p("google_app_id");
        if (TextUtils.isEmpty(p)) {
            return null;
        }
        return new rl4(p, em4Var.p("google_api_key"), em4Var.p("firebase_database_url"), em4Var.p("ga_trackingId"), em4Var.p("gcm_defaultSenderId"), em4Var.p("google_storage_bucket"), em4Var.p("recaptcha_site_key"), em4Var.p("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rl4)) {
            return false;
        }
        rl4 rl4Var = (rl4) obj;
        if (!Objects.equals(this.b, rl4Var.b) || !Objects.equals(this.a, rl4Var.a) || !Objects.equals(this.c, rl4Var.c) || !Objects.equals(this.d, rl4Var.d) || !Objects.equals(this.e, rl4Var.e) || !Objects.equals(this.f, rl4Var.f) || !Objects.equals(this.g, rl4Var.g) || !Objects.equals(this.h, rl4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        tp4 tp4Var = new tp4(this);
        tp4Var.a(this.b, "applicationId");
        tp4Var.a(this.a, "apiKey");
        tp4Var.a(this.c, "databaseUrl");
        tp4Var.a(this.e, "gcmSenderId");
        tp4Var.a(this.f, "storageBucket");
        tp4Var.a(this.g, "recaptchaSiteKey");
        tp4Var.a(this.h, "projectId");
        return tp4Var.toString();
    }
}
