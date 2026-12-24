package defpackage;

import java.util.List;
public final class hb0 extends z43 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final ib0 g;
    public final hc0 h;
    public final gc0 i;
    public final lb0 j;
    public final List k;
    public final int l;

    public hb0(String str, String str2, String str3, long j, Long l, boolean z, ib0 ib0Var, hc0 hc0Var, gc0 gc0Var, lb0 lb0Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = ib0Var;
        this.h = hc0Var;
        this.i = gc0Var;
        this.j = lb0Var;
        this.k = list;
        this.l = i;
    }

    public final gb0 a() {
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
            if (obj instanceof z43) {
                hb0 hb0Var = (hb0) ((z43) obj);
                if (this.a.equals(hb0Var.a) && this.b.equals(hb0Var.b)) {
                    String str = hb0Var.c;
                    String str2 = this.c;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    if (this.d == hb0Var.d) {
                        Long l = hb0Var.e;
                        Long l2 = this.e;
                        if (l2 == null) {
                            if (l != null) {
                                return false;
                            }
                        } else if (!l2.equals(l)) {
                            return false;
                        }
                        if (this.f == hb0Var.f && this.g.equals(hb0Var.g)) {
                            hc0 hc0Var = hb0Var.h;
                            hc0 hc0Var2 = this.h;
                            if (hc0Var2 == null) {
                                if (hc0Var != null) {
                                    return false;
                                }
                            } else if (!hc0Var2.equals(hc0Var)) {
                                return false;
                            }
                            gc0 gc0Var = hb0Var.i;
                            gc0 gc0Var2 = this.i;
                            if (gc0Var2 == null) {
                                if (gc0Var != null) {
                                    return false;
                                }
                            } else if (!gc0Var2.equals(gc0Var)) {
                                return false;
                            }
                            lb0 lb0Var = hb0Var.j;
                            lb0 lb0Var2 = this.j;
                            if (lb0Var2 == null) {
                                if (lb0Var != null) {
                                    return false;
                                }
                            } else if (!lb0Var2.equals(lb0Var)) {
                                return false;
                            }
                            List list = hb0Var.k;
                            List list2 = this.k;
                            if (list2 == null) {
                                if (list != null) {
                                    return false;
                                }
                            } else if (!list2.equals(list)) {
                                return false;
                            }
                            if (this.l == hb0Var.l) {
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
        hc0 hc0Var = this.h;
        if (hc0Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = hc0Var.hashCode();
        }
        int i5 = (hashCode7 ^ hashCode3) * 1000003;
        gc0 gc0Var = this.i;
        if (gc0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = gc0Var.hashCode();
        }
        int i6 = (i5 ^ hashCode4) * 1000003;
        lb0 lb0Var = this.j;
        if (lb0Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = lb0Var.hashCode();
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
        return xyb.i(sb, this.l, "}");
    }
}
