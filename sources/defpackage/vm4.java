package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class vm4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public vm4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = xmb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        z6f.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static vm4 a(Context context) {
        bza bzaVar = new bza(context, (byte) 2);
        String j = bzaVar.j("google_app_id");
        if (TextUtils.isEmpty(j)) {
            return null;
        }
        return new vm4(j, bzaVar.j("google_api_key"), bzaVar.j("firebase_database_url"), bzaVar.j("ga_trackingId"), bzaVar.j("gcm_defaultSenderId"), bzaVar.j("google_storage_bucket"), bzaVar.j("recaptcha_site_key"), bzaVar.j("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vm4)) {
            return false;
        }
        vm4 vm4Var = (vm4) obj;
        if (!Objects.equals(this.b, vm4Var.b) || !Objects.equals(this.a, vm4Var.a) || !Objects.equals(this.c, vm4Var.c) || !Objects.equals(this.d, vm4Var.d) || !Objects.equals(this.e, vm4Var.e) || !Objects.equals(this.f, vm4Var.f) || !Objects.equals(this.g, vm4Var.g) || !Objects.equals(this.h, vm4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        vt4 vt4Var = new vt4(this);
        vt4Var.e(this.b, "applicationId");
        vt4Var.e(this.a, "apiKey");
        vt4Var.e(this.c, "databaseUrl");
        vt4Var.e(this.e, "gcmSenderId");
        vt4Var.e(this.f, "storageBucket");
        vt4Var.e(this.g, "recaptchaSiteKey");
        vt4Var.e(this.h, "projectId");
        return vt4Var.toString();
    }
}
