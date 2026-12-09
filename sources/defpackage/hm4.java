package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class hm4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public hm4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = qlb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        o5f.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static hm4 a(Context context) {
        yxa yxaVar = new yxa(context);
        String d = yxaVar.d("google_app_id");
        if (TextUtils.isEmpty(d)) {
            return null;
        }
        return new hm4(d, yxaVar.d("google_api_key"), yxaVar.d("firebase_database_url"), yxaVar.d("ga_trackingId"), yxaVar.d("gcm_defaultSenderId"), yxaVar.d("google_storage_bucket"), yxaVar.d("recaptcha_site_key"), yxaVar.d("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hm4)) {
            return false;
        }
        hm4 hm4Var = (hm4) obj;
        if (!Objects.equals(this.b, hm4Var.b) || !Objects.equals(this.a, hm4Var.a) || !Objects.equals(this.c, hm4Var.c) || !Objects.equals(this.d, hm4Var.d) || !Objects.equals(this.e, hm4Var.e) || !Objects.equals(this.f, hm4Var.f) || !Objects.equals(this.g, hm4Var.g) || !Objects.equals(this.h, hm4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        kt4 kt4Var = new kt4(this);
        kt4Var.d(this.b, "applicationId");
        kt4Var.d(this.a, "apiKey");
        kt4Var.d(this.c, "databaseUrl");
        kt4Var.d(this.e, "gcmSenderId");
        kt4Var.d(this.f, "storageBucket");
        kt4Var.d(this.g, "recaptchaSiteKey");
        kt4Var.d(this.h, "projectId");
        return kt4Var.toString();
    }
}
