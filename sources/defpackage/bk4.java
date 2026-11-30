package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class bk4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public bk4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = ahb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        r0f.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static bk4 a(Context context) {
        ao4 ao4Var = new ao4(context, (byte) 27);
        String B = ao4Var.B("google_app_id");
        if (TextUtils.isEmpty(B)) {
            return null;
        }
        return new bk4(B, ao4Var.B("google_api_key"), ao4Var.B("firebase_database_url"), ao4Var.B("ga_trackingId"), ao4Var.B("gcm_defaultSenderId"), ao4Var.B("google_storage_bucket"), ao4Var.B("recaptcha_site_key"), ao4Var.B("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bk4)) {
            return false;
        }
        bk4 bk4Var = (bk4) obj;
        if (!Objects.equals(this.b, bk4Var.b) || !Objects.equals(this.a, bk4Var.a) || !Objects.equals(this.c, bk4Var.c) || !Objects.equals(this.d, bk4Var.d) || !Objects.equals(this.e, bk4Var.e) || !Objects.equals(this.f, bk4Var.f) || !Objects.equals(this.g, bk4Var.g) || !Objects.equals(this.h, bk4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        wn4 wn4Var = new wn4(this);
        wn4Var.a(this.b, "applicationId");
        wn4Var.a(this.a, "apiKey");
        wn4Var.a(this.c, "databaseUrl");
        wn4Var.a(this.e, "gcmSenderId");
        wn4Var.a(this.f, "storageBucket");
        wn4Var.a(this.g, "recaptchaSiteKey");
        wn4Var.a(this.h, "projectId");
        return wn4Var.toString();
    }
}
