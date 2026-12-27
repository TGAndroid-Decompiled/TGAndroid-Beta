package defpackage;

import java.util.Arrays;
public final class uc0 extends er6 {
    public final long a;
    public final Integer b;
    public final sa0 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final xc0 h;
    public final lc0 i;

    public uc0(long j, Integer num, sa0 sa0Var, long j2, byte[] bArr, String str, long j3, xc0 xc0Var, lc0 lc0Var) {
        this.a = j;
        this.b = num;
        this.c = sa0Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = xc0Var;
        this.i = lc0Var;
    }

    public final boolean equals(Object obj) {
        uc0 uc0Var;
        if (obj != this) {
            if (obj instanceof er6) {
                er6 er6Var = (er6) obj;
                uc0 uc0Var2 = (uc0) er6Var;
                if (this.a == uc0Var2.a) {
                    Integer num = uc0Var2.b;
                    Integer num2 = this.b;
                    if (num2 == null) {
                        if (num != null) {
                            return false;
                        }
                    } else if (!num2.equals(num)) {
                        return false;
                    }
                    sa0 sa0Var = uc0Var2.c;
                    sa0 sa0Var2 = this.c;
                    if (sa0Var2 == null) {
                        if (sa0Var != null) {
                            return false;
                        }
                    } else if (!sa0Var2.equals(sa0Var)) {
                        return false;
                    }
                    if (this.d == uc0Var2.d) {
                        if (er6Var instanceof uc0) {
                            uc0Var = (uc0) er6Var;
                        } else {
                            uc0Var = uc0Var2;
                        }
                        if (Arrays.equals(this.e, uc0Var.e)) {
                            String str = uc0Var2.f;
                            String str2 = this.f;
                            if (str2 == null) {
                                if (str != null) {
                                    return false;
                                }
                            } else if (!str2.equals(str)) {
                                return false;
                            }
                            if (this.g == uc0Var2.g) {
                                xc0 xc0Var = uc0Var2.h;
                                xc0 xc0Var2 = this.h;
                                if (xc0Var2 == null) {
                                    if (xc0Var != null) {
                                        return false;
                                    }
                                } else if (!xc0Var2.equals(xc0Var)) {
                                    return false;
                                }
                                lc0 lc0Var = uc0Var2.i;
                                lc0 lc0Var2 = this.i;
                                if (lc0Var2 == null) {
                                    if (lc0Var == null) {
                                        return true;
                                    }
                                    return false;
                                } else if (lc0Var2.equals(lc0Var)) {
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
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        int i2 = 0;
        Integer num = this.b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i3 = (i ^ hashCode) * 1000003;
        sa0 sa0Var = this.c;
        if (sa0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = sa0Var.hashCode();
        }
        long j2 = this.d;
        int hashCode5 = (((((i3 ^ hashCode2) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        long j3 = this.g;
        int i4 = (((hashCode5 ^ hashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        xc0 xc0Var = this.h;
        if (xc0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = xc0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode4) * 1000003;
        lc0 lc0Var = this.i;
        if (lc0Var != null) {
            i2 = lc0Var.hashCode();
        }
        return i5 ^ i2;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
