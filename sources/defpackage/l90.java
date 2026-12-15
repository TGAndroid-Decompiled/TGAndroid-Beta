package defpackage;
public final class l90 extends s23 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final w90 k;
    public final r90 l;
    public final o90 m;

    public l90(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, w90 w90Var, r90 r90Var, o90 o90Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = w90Var;
        this.l = r90Var;
        this.m = o90Var;
    }

    public final k90 a() {
        ?? obj = new Object();
        obj.a = this.b;
        obj.b = this.c;
        obj.c = this.d;
        obj.d = this.e;
        obj.e = this.f;
        obj.f = this.g;
        obj.g = this.h;
        obj.h = this.i;
        obj.i = this.j;
        obj.j = this.k;
        obj.k = this.l;
        obj.l = this.m;
        obj.m = (byte) 1;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof s23) {
                l90 l90Var = (l90) ((s23) obj);
                if (this.b.equals(l90Var.b) && this.c.equals(l90Var.c) && this.d == l90Var.d && this.e.equals(l90Var.e)) {
                    String str = l90Var.f;
                    String str2 = this.f;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    String str3 = l90Var.g;
                    String str4 = this.g;
                    if (str4 == null) {
                        if (str3 != null) {
                            return false;
                        }
                    } else if (!str4.equals(str3)) {
                        return false;
                    }
                    String str5 = l90Var.h;
                    String str6 = this.h;
                    if (str6 == null) {
                        if (str5 != null) {
                            return false;
                        }
                    } else if (!str6.equals(str5)) {
                        return false;
                    }
                    if (this.i.equals(l90Var.i) && this.j.equals(l90Var.j)) {
                        w90 w90Var = l90Var.k;
                        w90 w90Var2 = this.k;
                        if (w90Var2 == null) {
                            if (w90Var != null) {
                                return false;
                            }
                        } else if (!w90Var2.equals(w90Var)) {
                            return false;
                        }
                        r90 r90Var = l90Var.l;
                        r90 r90Var2 = this.l;
                        if (r90Var2 == null) {
                            if (r90Var != null) {
                                return false;
                            }
                        } else if (!r90Var2.equals(r90Var)) {
                            return false;
                        }
                        o90 o90Var = l90Var.m;
                        o90 o90Var2 = this.m;
                        if (o90Var2 == null) {
                            if (o90Var == null) {
                                return true;
                            }
                            return false;
                        } else if (o90Var2.equals(o90Var)) {
                            return true;
                        } else {
                            return false;
                        }
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6 = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        int i = 0;
        String str = this.f;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = (hashCode6 ^ hashCode) * 1000003;
        String str2 = this.g;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        String str3 = this.h;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int hashCode7 = (((((i3 ^ hashCode3) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        w90 w90Var = this.k;
        if (w90Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = w90Var.hashCode();
        }
        int i4 = (hashCode7 ^ hashCode4) * 1000003;
        r90 r90Var = this.l;
        if (r90Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = r90Var.hashCode();
        }
        int i5 = (i4 ^ hashCode5) * 1000003;
        o90 o90Var = this.m;
        if (o90Var != null) {
            i = o90Var.hashCode();
        }
        return i5 ^ i;
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
