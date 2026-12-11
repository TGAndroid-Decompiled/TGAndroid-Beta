package defpackage;

import java.util.Arrays;
public final class kb0 extends wj6 {
    public final long a;
    public final Integer b;
    public final i90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final nb0 h;
    public final bb0 i;

    public kb0(long j, Integer num, i90 i90Var, long j2, byte[] bArr, String str, long j3, nb0 nb0Var, bb0 bb0Var) {
        this.a = j;
        this.b = num;
        this.c = i90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = nb0Var;
        this.i = bb0Var;
    }

    public final boolean equals(Object obj) {
        kb0 kb0Var;
        if (obj != this) {
            if (obj instanceof wj6) {
                wj6 wj6Var = (wj6) obj;
                kb0 kb0Var2 = (kb0) wj6Var;
                if (this.a == kb0Var2.a) {
                    Integer num = kb0Var2.b;
                    Integer num2 = this.b;
                    if (num2 == null) {
                        if (num != null) {
                            return false;
                        }
                    } else if (!num2.equals(num)) {
                        return false;
                    }
                    i90 i90Var = kb0Var2.c;
                    i90 i90Var2 = this.c;
                    if (i90Var2 == null) {
                        if (i90Var != null) {
                            return false;
                        }
                    } else if (!i90Var2.equals(i90Var)) {
                        return false;
                    }
                    if (this.d == kb0Var2.d) {
                        if (wj6Var instanceof kb0) {
                            kb0Var = (kb0) wj6Var;
                        } else {
                            kb0Var = kb0Var2;
                        }
                        if (Arrays.equals(this.e, kb0Var.e)) {
                            String str = kb0Var2.f;
                            String str2 = this.f;
                            if (str2 == null) {
                                if (str != null) {
                                    return false;
                                }
                            } else if (!str2.equals(str)) {
                                return false;
                            }
                            if (this.g == kb0Var2.g) {
                                nb0 nb0Var = kb0Var2.h;
                                nb0 nb0Var2 = this.h;
                                if (nb0Var2 == null) {
                                    if (nb0Var != null) {
                                        return false;
                                    }
                                } else if (!nb0Var2.equals(nb0Var)) {
                                    return false;
                                }
                                bb0 bb0Var = kb0Var2.i;
                                bb0 bb0Var2 = this.i;
                                if (bb0Var2 == null) {
                                    if (bb0Var == null) {
                                        return true;
                                    }
                                    return false;
                                } else if (bb0Var2.equals(bb0Var)) {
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
        i90 i90Var = this.c;
        if (i90Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = i90Var.hashCode();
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
        nb0 nb0Var = this.h;
        if (nb0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = nb0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode4) * 1000003;
        bb0 bb0Var = this.i;
        if (bb0Var != null) {
            i2 = bb0Var.hashCode();
        }
        return i5 ^ i2;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
