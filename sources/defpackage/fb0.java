package defpackage;

import java.util.Arrays;
public final class fb0 extends si6 {
    public final long a;
    public final Integer b;
    public final d90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final ib0 h;
    public final wa0 i;

    public fb0(long j, Integer num, d90 d90Var, long j2, byte[] bArr, String str, long j3, ib0 ib0Var, wa0 wa0Var) {
        this.a = j;
        this.b = num;
        this.c = d90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = ib0Var;
        this.i = wa0Var;
    }

    public final boolean equals(Object obj) {
        fb0 fb0Var;
        if (obj != this) {
            if (obj instanceof si6) {
                si6 si6Var = (si6) obj;
                fb0 fb0Var2 = (fb0) si6Var;
                if (this.a == fb0Var2.a) {
                    Integer num = fb0Var2.b;
                    Integer num2 = this.b;
                    if (num2 == null) {
                        if (num != null) {
                            return false;
                        }
                    } else if (!num2.equals(num)) {
                        return false;
                    }
                    d90 d90Var = fb0Var2.c;
                    d90 d90Var2 = this.c;
                    if (d90Var2 == null) {
                        if (d90Var != null) {
                            return false;
                        }
                    } else if (!d90Var2.equals(d90Var)) {
                        return false;
                    }
                    if (this.d == fb0Var2.d) {
                        if (si6Var instanceof fb0) {
                            fb0Var = (fb0) si6Var;
                        } else {
                            fb0Var = fb0Var2;
                        }
                        if (Arrays.equals(this.e, fb0Var.e)) {
                            String str = fb0Var2.f;
                            String str2 = this.f;
                            if (str2 == null) {
                                if (str != null) {
                                    return false;
                                }
                            } else if (!str2.equals(str)) {
                                return false;
                            }
                            if (this.g == fb0Var2.g) {
                                ib0 ib0Var = fb0Var2.h;
                                ib0 ib0Var2 = this.h;
                                if (ib0Var2 == null) {
                                    if (ib0Var != null) {
                                        return false;
                                    }
                                } else if (!ib0Var2.equals(ib0Var)) {
                                    return false;
                                }
                                wa0 wa0Var = fb0Var2.i;
                                wa0 wa0Var2 = this.i;
                                if (wa0Var2 == null) {
                                    if (wa0Var == null) {
                                        return true;
                                    }
                                    return false;
                                } else if (wa0Var2.equals(wa0Var)) {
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
        d90 d90Var = this.c;
        if (d90Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = d90Var.hashCode();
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
        ib0 ib0Var = this.h;
        if (ib0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = ib0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode4) * 1000003;
        wa0 wa0Var = this.i;
        if (wa0Var != null) {
            i2 = wa0Var.hashCode();
        }
        return i5 ^ i2;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
