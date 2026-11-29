package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class dk4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public dk4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = dgb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        hze.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static dk4 a(Context context) {
        pk4 pk4Var = new pk4(context, (byte) 29);
        String n = pk4Var.n("google_app_id");
        if (TextUtils.isEmpty(n)) {
            return null;
        }
        return new dk4(n, pk4Var.n("google_api_key"), pk4Var.n("firebase_database_url"), pk4Var.n("ga_trackingId"), pk4Var.n("gcm_defaultSenderId"), pk4Var.n("google_storage_bucket"), pk4Var.n("recaptcha_site_key"), pk4Var.n("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dk4)) {
            return false;
        }
        dk4 dk4Var = (dk4) obj;
        if (!Objects.equals(this.b, dk4Var.b) || !Objects.equals(this.a, dk4Var.a) || !Objects.equals(this.c, dk4Var.c) || !Objects.equals(this.d, dk4Var.d) || !Objects.equals(this.e, dk4Var.e) || !Objects.equals(this.f, dk4Var.f) || !Objects.equals(this.g, dk4Var.g) || !Objects.equals(this.h, dk4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        do4 do4Var = new do4(this);
        do4Var.a(this.b, "applicationId");
        do4Var.a(this.a, "apiKey");
        do4Var.a(this.c, "databaseUrl");
        do4Var.a(this.e, "gcmSenderId");
        do4Var.a(this.f, "storageBucket");
        do4Var.a(this.g, "recaptchaSiteKey");
        do4Var.a(this.h, "projectId");
        return do4Var.toString();
    }
}
