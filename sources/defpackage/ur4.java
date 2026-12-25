package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class ur4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public ur4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = ewb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        rjf.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static ur4 a(Context context) {
        f5b f5bVar = new f5b(context);
        String c = f5bVar.c("google_app_id");
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        return new ur4(c, f5bVar.c("google_api_key"), f5bVar.c("firebase_database_url"), f5bVar.c("ga_trackingId"), f5bVar.c("gcm_defaultSenderId"), f5bVar.c("google_storage_bucket"), f5bVar.c("recaptcha_site_key"), f5bVar.c("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ur4)) {
            return false;
        }
        ur4 ur4Var = (ur4) obj;
        if (!Objects.equals(this.b, ur4Var.b) || !Objects.equals(this.a, ur4Var.a) || !Objects.equals(this.c, ur4Var.c) || !Objects.equals(this.d, ur4Var.d) || !Objects.equals(this.e, ur4Var.e) || !Objects.equals(this.f, ur4Var.f) || !Objects.equals(this.g, ur4Var.g) || !Objects.equals(this.h, ur4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        at4 at4Var = new at4(this);
        at4Var.b(this.b, "applicationId");
        at4Var.b(this.a, "apiKey");
        at4Var.b(this.c, "databaseUrl");
        at4Var.b(this.e, "gcmSenderId");
        at4Var.b(this.f, "storageBucket");
        at4Var.b(this.g, "recaptchaSiteKey");
        at4Var.b(this.h, "projectId");
        return at4Var.toString();
    }
}
