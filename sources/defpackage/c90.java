package defpackage;
public final class c90 extends h13 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final n90 k;
    public final i90 l;
    public final f90 m;

    public c90(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, n90 n90Var, i90 i90Var, f90 f90Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = n90Var;
        this.l = i90Var;
        this.m = f90Var;
    }

    public final b90 a() {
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
            if (obj instanceof h13) {
                c90 c90Var = (c90) ((h13) obj);
                if (this.b.equals(c90Var.b) && this.c.equals(c90Var.c) && this.d == c90Var.d && this.e.equals(c90Var.e)) {
                    String str = c90Var.f;
                    String str2 = this.f;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    String str3 = c90Var.g;
                    String str4 = this.g;
                    if (str4 == null) {
                        if (str3 != null) {
                            return false;
                        }
                    } else if (!str4.equals(str3)) {
                        return false;
                    }
                    String str5 = c90Var.h;
                    String str6 = this.h;
                    if (str6 == null) {
                        if (str5 != null) {
                            return false;
                        }
                    } else if (!str6.equals(str5)) {
                        return false;
                    }
                    if (this.i.equals(c90Var.i) && this.j.equals(c90Var.j)) {
                        n90 n90Var = c90Var.k;
                        n90 n90Var2 = this.k;
                        if (n90Var2 == null) {
                            if (n90Var != null) {
                                return false;
                            }
                        } else if (!n90Var2.equals(n90Var)) {
                            return false;
                        }
                        i90 i90Var = c90Var.l;
                        i90 i90Var2 = this.l;
                        if (i90Var2 == null) {
                            if (i90Var != null) {
                                return false;
                            }
                        } else if (!i90Var2.equals(i90Var)) {
                            return false;
                        }
                        f90 f90Var = c90Var.m;
                        f90 f90Var2 = this.m;
                        if (f90Var2 == null) {
                            if (f90Var == null) {
                                return true;
                            }
                            return false;
                        } else if (f90Var2.equals(f90Var)) {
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
        n90 n90Var = this.k;
        if (n90Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = n90Var.hashCode();
        }
        int i4 = (hashCode7 ^ hashCode4) * 1000003;
        i90 i90Var = this.l;
        if (i90Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = i90Var.hashCode();
        }
        int i5 = (i4 ^ hashCode5) * 1000003;
        f90 f90Var = this.m;
        if (f90Var != null) {
            i = f90Var.hashCode();
        }
        return i5 ^ i;
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
