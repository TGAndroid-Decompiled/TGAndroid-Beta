package defpackage;

import java.util.Arrays;
public final class ma0 extends ih6 {
    public final long a;
    public final Integer b;
    public final k80 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final pa0 h;
    public final da0 i;

    public ma0(long j, Integer num, k80 k80Var, long j2, byte[] bArr, String str, long j3, pa0 pa0Var, da0 da0Var) {
        this.a = j;
        this.b = num;
        this.c = k80Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = pa0Var;
        this.i = da0Var;
    }

    public final boolean equals(Object obj) {
        ma0 ma0Var;
        if (obj != this) {
            if (obj instanceof ih6) {
                ih6 ih6Var = (ih6) obj;
                ma0 ma0Var2 = (ma0) ih6Var;
                if (this.a == ma0Var2.a) {
                    Integer num = ma0Var2.b;
                    Integer num2 = this.b;
                    if (num2 == null) {
                        if (num != null) {
                            return false;
                        }
                    } else if (!num2.equals(num)) {
                        return false;
                    }
                    k80 k80Var = ma0Var2.c;
                    k80 k80Var2 = this.c;
                    if (k80Var2 == null) {
                        if (k80Var != null) {
                            return false;
                        }
                    } else if (!k80Var2.equals(k80Var)) {
                        return false;
                    }
                    if (this.d == ma0Var2.d) {
                        if (ih6Var instanceof ma0) {
                            ma0Var = (ma0) ih6Var;
                        } else {
                            ma0Var = ma0Var2;
                        }
                        if (Arrays.equals(this.e, ma0Var.e)) {
                            String str = ma0Var2.f;
                            String str2 = this.f;
                            if (str2 == null) {
                                if (str != null) {
                                    return false;
                                }
                            } else if (!str2.equals(str)) {
                                return false;
                            }
                            if (this.g == ma0Var2.g) {
                                pa0 pa0Var = ma0Var2.h;
                                pa0 pa0Var2 = this.h;
                                if (pa0Var2 == null) {
                                    if (pa0Var != null) {
                                        return false;
                                    }
                                } else if (!pa0Var2.equals(pa0Var)) {
                                    return false;
                                }
                                da0 da0Var = ma0Var2.i;
                                da0 da0Var2 = this.i;
                                if (da0Var2 == null) {
                                    if (da0Var == null) {
                                        return true;
                                    }
                                    return false;
                                } else if (da0Var2.equals(da0Var)) {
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
        k80 k80Var = this.c;
        if (k80Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = k80Var.hashCode();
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
        pa0 pa0Var = this.h;
        if (pa0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = pa0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode4) * 1000003;
        da0 da0Var = this.i;
        if (da0Var != null) {
            i2 = da0Var.hashCode();
        }
        return i5 ^ i2;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
