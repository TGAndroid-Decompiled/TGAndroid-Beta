package defpackage;

import java.util.Arrays;
public final class lb0 extends xk6 {
    public final long a;
    public final Integer b;
    public final j90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final ob0 h;
    public final cb0 i;

    public lb0(long j, Integer num, j90 j90Var, long j2, byte[] bArr, String str, long j3, ob0 ob0Var, cb0 cb0Var) {
        this.a = j;
        this.b = num;
        this.c = j90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = ob0Var;
        this.i = cb0Var;
    }

    public final boolean equals(Object obj) {
        lb0 lb0Var;
        if (obj != this) {
            if (obj instanceof xk6) {
                xk6 xk6Var = (xk6) obj;
                lb0 lb0Var2 = (lb0) xk6Var;
                if (this.a == lb0Var2.a) {
                    Integer num = lb0Var2.b;
                    Integer num2 = this.b;
                    if (num2 == null) {
                        if (num != null) {
                            return false;
                        }
                    } else if (!num2.equals(num)) {
                        return false;
                    }
                    j90 j90Var = lb0Var2.c;
                    j90 j90Var2 = this.c;
                    if (j90Var2 == null) {
                        if (j90Var != null) {
                            return false;
                        }
                    } else if (!j90Var2.equals(j90Var)) {
                        return false;
                    }
                    if (this.d == lb0Var2.d) {
                        if (xk6Var instanceof lb0) {
                            lb0Var = (lb0) xk6Var;
                        } else {
                            lb0Var = lb0Var2;
                        }
                        if (Arrays.equals(this.e, lb0Var.e)) {
                            String str = lb0Var2.f;
                            String str2 = this.f;
                            if (str2 == null) {
                                if (str != null) {
                                    return false;
                                }
                            } else if (!str2.equals(str)) {
                                return false;
                            }
                            if (this.g == lb0Var2.g) {
                                ob0 ob0Var = lb0Var2.h;
                                ob0 ob0Var2 = this.h;
                                if (ob0Var2 == null) {
                                    if (ob0Var != null) {
                                        return false;
                                    }
                                } else if (!ob0Var2.equals(ob0Var)) {
                                    return false;
                                }
                                cb0 cb0Var = lb0Var2.i;
                                cb0 cb0Var2 = this.i;
                                if (cb0Var2 == null) {
                                    if (cb0Var == null) {
                                        return true;
                                    }
                                    return false;
                                } else if (cb0Var2.equals(cb0Var)) {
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
        j90 j90Var = this.c;
        if (j90Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = j90Var.hashCode();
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
        ob0 ob0Var = this.h;
        if (ob0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = ob0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode4) * 1000003;
        cb0 cb0Var = this.i;
        if (cb0Var != null) {
            i2 = cb0Var.hashCode();
        }
        return i5 ^ i2;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
