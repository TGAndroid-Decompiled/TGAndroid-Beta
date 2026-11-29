package defpackage;

import java.util.Arrays;
public final class cb0 extends ag6 {
    public final long a;
    public final Integer b;
    public final a90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final fb0 h;
    public final ta0 i;

    public cb0(long j, Integer num, a90 a90Var, long j2, byte[] bArr, String str, long j3, fb0 fb0Var, ta0 ta0Var) {
        this.a = j;
        this.b = num;
        this.c = a90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = fb0Var;
        this.i = ta0Var;
    }

    public final boolean equals(Object obj) {
        cb0 cb0Var;
        if (obj != this) {
            if (obj instanceof ag6) {
                ag6 ag6Var = (ag6) obj;
                cb0 cb0Var2 = (cb0) ag6Var;
                if (this.a == cb0Var2.a) {
                    Integer num = cb0Var2.b;
                    Integer num2 = this.b;
                    if (num2 == null) {
                        if (num != null) {
                            return false;
                        }
                    } else if (!num2.equals(num)) {
                        return false;
                    }
                    a90 a90Var = cb0Var2.c;
                    a90 a90Var2 = this.c;
                    if (a90Var2 == null) {
                        if (a90Var != null) {
                            return false;
                        }
                    } else if (!a90Var2.equals(a90Var)) {
                        return false;
                    }
                    if (this.d == cb0Var2.d) {
                        if (ag6Var instanceof cb0) {
                            cb0Var = (cb0) ag6Var;
                        } else {
                            cb0Var = cb0Var2;
                        }
                        if (Arrays.equals(this.e, cb0Var.e)) {
                            String str = cb0Var2.f;
                            String str2 = this.f;
                            if (str2 == null) {
                                if (str != null) {
                                    return false;
                                }
                            } else if (!str2.equals(str)) {
                                return false;
                            }
                            if (this.g == cb0Var2.g) {
                                fb0 fb0Var = cb0Var2.h;
                                fb0 fb0Var2 = this.h;
                                if (fb0Var2 == null) {
                                    if (fb0Var != null) {
                                        return false;
                                    }
                                } else if (!fb0Var2.equals(fb0Var)) {
                                    return false;
                                }
                                ta0 ta0Var = cb0Var2.i;
                                ta0 ta0Var2 = this.i;
                                if (ta0Var2 == null) {
                                    if (ta0Var == null) {
                                        return true;
                                    }
                                    return false;
                                } else if (ta0Var2.equals(ta0Var)) {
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
        a90 a90Var = this.c;
        if (a90Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = a90Var.hashCode();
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
        fb0 fb0Var = this.h;
        if (fb0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = fb0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode4) * 1000003;
        ta0 ta0Var = this.i;
        if (ta0Var != null) {
            i2 = ta0Var.hashCode();
        }
        return i5 ^ i2;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
