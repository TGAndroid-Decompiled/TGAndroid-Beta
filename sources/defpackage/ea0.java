package defpackage;
public final class ea0 extends x13 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final pa0 k;
    public final ka0 l;
    public final ha0 m;

    public ea0(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, pa0 pa0Var, ka0 ka0Var, ha0 ha0Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = pa0Var;
        this.l = ka0Var;
        this.m = ha0Var;
    }

    public final da0 a() {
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
            if (obj instanceof x13) {
                ea0 ea0Var = (ea0) ((x13) obj);
                if (this.b.equals(ea0Var.b) && this.c.equals(ea0Var.c) && this.d == ea0Var.d && this.e.equals(ea0Var.e)) {
                    String str = ea0Var.f;
                    String str2 = this.f;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    String str3 = ea0Var.g;
                    String str4 = this.g;
                    if (str4 == null) {
                        if (str3 != null) {
                            return false;
                        }
                    } else if (!str4.equals(str3)) {
                        return false;
                    }
                    String str5 = ea0Var.h;
                    String str6 = this.h;
                    if (str6 == null) {
                        if (str5 != null) {
                            return false;
                        }
                    } else if (!str6.equals(str5)) {
                        return false;
                    }
                    if (this.i.equals(ea0Var.i) && this.j.equals(ea0Var.j)) {
                        pa0 pa0Var = ea0Var.k;
                        pa0 pa0Var2 = this.k;
                        if (pa0Var2 == null) {
                            if (pa0Var != null) {
                                return false;
                            }
                        } else if (!pa0Var2.equals(pa0Var)) {
                            return false;
                        }
                        ka0 ka0Var = ea0Var.l;
                        ka0 ka0Var2 = this.l;
                        if (ka0Var2 == null) {
                            if (ka0Var != null) {
                                return false;
                            }
                        } else if (!ka0Var2.equals(ka0Var)) {
                            return false;
                        }
                        ha0 ha0Var = ea0Var.m;
                        ha0 ha0Var2 = this.m;
                        if (ha0Var2 == null) {
                            if (ha0Var == null) {
                                return true;
                            }
                            return false;
                        } else if (ha0Var2.equals(ha0Var)) {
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
        pa0 pa0Var = this.k;
        if (pa0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = pa0Var.hashCode();
        }
        int i4 = (hashCode7 ^ hashCode4) * 1000003;
        ka0 ka0Var = this.l;
        if (ka0Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = ka0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode5) * 1000003;
        ha0 ha0Var = this.m;
        if (ha0Var != null) {
            i = ha0Var.hashCode();
        }
        return i5 ^ i;
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
