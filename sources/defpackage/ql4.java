package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class ql4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public ql4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = yib.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        u2f.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static ql4 a(Context context) {
        dm4 dm4Var = new dm4(context, (byte) 29);
        String p = dm4Var.p("google_app_id");
        if (TextUtils.isEmpty(p)) {
            return null;
        }
        return new ql4(p, dm4Var.p("google_api_key"), dm4Var.p("firebase_database_url"), dm4Var.p("ga_trackingId"), dm4Var.p("gcm_defaultSenderId"), dm4Var.p("google_storage_bucket"), dm4Var.p("recaptcha_site_key"), dm4Var.p("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ql4)) {
            return false;
        }
        ql4 ql4Var = (ql4) obj;
        if (!Objects.equals(this.b, ql4Var.b) || !Objects.equals(this.a, ql4Var.a) || !Objects.equals(this.c, ql4Var.c) || !Objects.equals(this.d, ql4Var.d) || !Objects.equals(this.e, ql4Var.e) || !Objects.equals(this.f, ql4Var.f) || !Objects.equals(this.g, ql4Var.g) || !Objects.equals(this.h, ql4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        sp4 sp4Var = new sp4(this);
        sp4Var.a(this.b, "applicationId");
        sp4Var.a(this.a, "apiKey");
        sp4Var.a(this.c, "databaseUrl");
        sp4Var.a(this.e, "gcmSenderId");
        sp4Var.a(this.f, "storageBucket");
        sp4Var.a(this.g, "recaptchaSiteKey");
        sp4Var.a(this.h, "projectId");
        return sp4Var.toString();
    }
}
