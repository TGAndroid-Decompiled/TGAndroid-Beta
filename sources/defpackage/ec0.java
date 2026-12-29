package defpackage;

import java.util.Arrays;
public final class ec0 extends sl6 {
    public final long a;
    public final Integer b;
    public final ca0 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final hc0 h;
    public final vb0 i;

    public ec0(long j, Integer num, ca0 ca0Var, long j2, byte[] bArr, String str, long j3, hc0 hc0Var, vb0 vb0Var) {
        this.a = j;
        this.b = num;
        this.c = ca0Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = hc0Var;
        this.i = vb0Var;
    }

    public final boolean equals(Object obj) {
        ec0 ec0Var;
        if (obj != this) {
            if (obj instanceof sl6) {
                sl6 sl6Var = (sl6) obj;
                ec0 ec0Var2 = (ec0) sl6Var;
                if (this.a == ec0Var2.a) {
                    Integer num = ec0Var2.b;
                    Integer num2 = this.b;
                    if (num2 == null) {
                        if (num != null) {
                            return false;
                        }
                    } else if (!num2.equals(num)) {
                        return false;
                    }
                    ca0 ca0Var = ec0Var2.c;
                    ca0 ca0Var2 = this.c;
                    if (ca0Var2 == null) {
                        if (ca0Var != null) {
                            return false;
                        }
                    } else if (!ca0Var2.equals(ca0Var)) {
                        return false;
                    }
                    if (this.d == ec0Var2.d) {
                        if (sl6Var instanceof ec0) {
                            ec0Var = (ec0) sl6Var;
                        } else {
                            ec0Var = ec0Var2;
                        }
                        if (Arrays.equals(this.e, ec0Var.e)) {
                            String str = ec0Var2.f;
                            String str2 = this.f;
                            if (str2 == null) {
                                if (str != null) {
                                    return false;
                                }
                            } else if (!str2.equals(str)) {
                                return false;
                            }
                            if (this.g == ec0Var2.g) {
                                hc0 hc0Var = ec0Var2.h;
                                hc0 hc0Var2 = this.h;
                                if (hc0Var2 == null) {
                                    if (hc0Var != null) {
                                        return false;
                                    }
                                } else if (!hc0Var2.equals(hc0Var)) {
                                    return false;
                                }
                                vb0 vb0Var = ec0Var2.i;
                                vb0 vb0Var2 = this.i;
                                if (vb0Var2 == null) {
                                    if (vb0Var == null) {
                                        return true;
                                    }
                                    return false;
                                } else if (vb0Var2.equals(vb0Var)) {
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
        ca0 ca0Var = this.c;
        if (ca0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = ca0Var.hashCode();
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
        hc0 hc0Var = this.h;
        if (hc0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = hc0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode4) * 1000003;
        vb0 vb0Var = this.i;
        if (vb0Var != null) {
            i2 = vb0Var.hashCode();
        }
        return i5 ^ i2;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
