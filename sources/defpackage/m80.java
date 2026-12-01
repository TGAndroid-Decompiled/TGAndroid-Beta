package defpackage;
public final class m80 extends f13 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final x80 k;
    public final s80 l;
    public final p80 m;

    public m80(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, x80 x80Var, s80 s80Var, p80 p80Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = x80Var;
        this.l = s80Var;
        this.m = p80Var;
    }

    public final l80 a() {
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
            if (obj instanceof f13) {
                m80 m80Var = (m80) ((f13) obj);
                if (this.b.equals(m80Var.b) && this.c.equals(m80Var.c) && this.d == m80Var.d && this.e.equals(m80Var.e)) {
                    String str = m80Var.f;
                    String str2 = this.f;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    String str3 = m80Var.g;
                    String str4 = this.g;
                    if (str4 == null) {
                        if (str3 != null) {
                            return false;
                        }
                    } else if (!str4.equals(str3)) {
                        return false;
                    }
                    String str5 = m80Var.h;
                    String str6 = this.h;
                    if (str6 == null) {
                        if (str5 != null) {
                            return false;
                        }
                    } else if (!str6.equals(str5)) {
                        return false;
                    }
                    if (this.i.equals(m80Var.i) && this.j.equals(m80Var.j)) {
                        x80 x80Var = m80Var.k;
                        x80 x80Var2 = this.k;
                        if (x80Var2 == null) {
                            if (x80Var != null) {
                                return false;
                            }
                        } else if (!x80Var2.equals(x80Var)) {
                            return false;
                        }
                        s80 s80Var = m80Var.l;
                        s80 s80Var2 = this.l;
                        if (s80Var2 == null) {
                            if (s80Var != null) {
                                return false;
                            }
                        } else if (!s80Var2.equals(s80Var)) {
                            return false;
                        }
                        p80 p80Var = m80Var.m;
                        p80 p80Var2 = this.m;
                        if (p80Var2 == null) {
                            if (p80Var == null) {
                                return true;
                            }
                            return false;
                        } else if (p80Var2.equals(p80Var)) {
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
        x80 x80Var = this.k;
        if (x80Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = x80Var.hashCode();
        }
        int i4 = (hashCode7 ^ hashCode4) * 1000003;
        s80 s80Var = this.l;
        if (s80Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = s80Var.hashCode();
        }
        int i5 = (i4 ^ hashCode5) * 1000003;
        p80 p80Var = this.m;
        if (p80Var != null) {
            i = p80Var.hashCode();
        }
        return i5 ^ i;
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
