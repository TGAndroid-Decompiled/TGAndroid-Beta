package defpackage;

import java.util.List;
public final class v90 extends f23 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final w90 g;
    public final va0 h;
    public final ua0 i;
    public final z90 j;
    public final List k;
    public final int l;

    public v90(String str, String str2, String str3, long j, Long l, boolean z, w90 w90Var, va0 va0Var, ua0 ua0Var, z90 z90Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = w90Var;
        this.h = va0Var;
        this.i = ua0Var;
        this.j = z90Var;
        this.k = list;
        this.l = i;
    }

    public final u90 a() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.b = this.b;
        obj.c = this.c;
        obj.d = this.d;
        obj.e = this.e;
        obj.f = this.f;
        obj.g = this.g;
        obj.h = this.h;
        obj.i = this.i;
        obj.j = this.j;
        obj.k = this.k;
        obj.l = this.l;
        obj.m = (byte) 7;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof f23) {
                v90 v90Var = (v90) ((f23) obj);
                if (this.a.equals(v90Var.a) && this.b.equals(v90Var.b)) {
                    String str = v90Var.c;
                    String str2 = this.c;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    if (this.d == v90Var.d) {
                        Long l = v90Var.e;
                        Long l2 = this.e;
                        if (l2 == null) {
                            if (l != null) {
                                return false;
                            }
                        } else if (!l2.equals(l)) {
                            return false;
                        }
                        if (this.f == v90Var.f && this.g.equals(v90Var.g)) {
                            va0 va0Var = v90Var.h;
                            va0 va0Var2 = this.h;
                            if (va0Var2 == null) {
                                if (va0Var != null) {
                                    return false;
                                }
                            } else if (!va0Var2.equals(va0Var)) {
                                return false;
                            }
                            ua0 ua0Var = v90Var.i;
                            ua0 ua0Var2 = this.i;
                            if (ua0Var2 == null) {
                                if (ua0Var != null) {
                                    return false;
                                }
                            } else if (!ua0Var2.equals(ua0Var)) {
                                return false;
                            }
                            z90 z90Var = v90Var.j;
                            z90 z90Var2 = this.j;
                            if (z90Var2 == null) {
                                if (z90Var != null) {
                                    return false;
                                }
                            } else if (!z90Var2.equals(z90Var)) {
                                return false;
                            }
                            List list = v90Var.k;
                            List list2 = this.k;
                            if (list2 == null) {
                                if (list != null) {
                                    return false;
                                }
                            } else if (!list2.equals(list)) {
                                return false;
                            }
                            if (this.l == v90Var.l) {
                                return true;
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
        int i;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6 = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        int i2 = 0;
        String str = this.c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        long j = this.d;
        int i3 = (((hashCode6 ^ hashCode) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        if (l == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = l.hashCode();
        }
        int i4 = (i3 ^ hashCode2) * 1000003;
        if (this.f) {
            i = 1231;
        } else {
            i = 1237;
        }
        int hashCode7 = (((i4 ^ i) * 1000003) ^ this.g.hashCode()) * 1000003;
        va0 va0Var = this.h;
        if (va0Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = va0Var.hashCode();
        }
        int i5 = (hashCode7 ^ hashCode3) * 1000003;
        ua0 ua0Var = this.i;
        if (ua0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = ua0Var.hashCode();
        }
        int i6 = (i5 ^ hashCode4) * 1000003;
        z90 z90Var = this.j;
        if (z90Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = z90Var.hashCode();
        }
        int i7 = (i6 ^ hashCode5) * 1000003;
        List list = this.k;
        if (list != null) {
            i2 = list.hashCode();
        }
        return ((i7 ^ i2) * 1000003) ^ this.l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session{generator=");
        sb.append(this.a);
        sb.append(", identifier=");
        sb.append(this.b);
        sb.append(", appQualitySessionId=");
        sb.append(this.c);
        sb.append(", startedAt=");
        sb.append(this.d);
        sb.append(", endedAt=");
        sb.append(this.e);
        sb.append(", crashed=");
        sb.append(this.f);
        sb.append(", app=");
        sb.append(this.g);
        sb.append(", user=");
        sb.append(this.h);
        sb.append(", os=");
        sb.append(this.i);
        sb.append(", device=");
        sb.append(this.j);
        sb.append(", events=");
        sb.append(this.k);
        sb.append(", generatorType=");
        return gp9.l(sb, this.l, "}");
    }
}
