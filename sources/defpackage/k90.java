package defpackage;

import java.util.List;
public final class k90 extends x13 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final l90 g;
    public final ka0 h;
    public final ja0 i;
    public final o90 j;
    public final List k;
    public final int l;

    public k90(String str, String str2, String str3, long j, Long l, boolean z, l90 l90Var, ka0 ka0Var, ja0 ja0Var, o90 o90Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = l90Var;
        this.h = ka0Var;
        this.i = ja0Var;
        this.j = o90Var;
        this.k = list;
        this.l = i;
    }

    public final j90 a() {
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
            if (obj instanceof x13) {
                k90 k90Var = (k90) ((x13) obj);
                if (this.a.equals(k90Var.a) && this.b.equals(k90Var.b)) {
                    String str = k90Var.c;
                    String str2 = this.c;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    if (this.d == k90Var.d) {
                        Long l = k90Var.e;
                        Long l2 = this.e;
                        if (l2 == null) {
                            if (l != null) {
                                return false;
                            }
                        } else if (!l2.equals(l)) {
                            return false;
                        }
                        if (this.f == k90Var.f && this.g.equals(k90Var.g)) {
                            ka0 ka0Var = k90Var.h;
                            ka0 ka0Var2 = this.h;
                            if (ka0Var2 == null) {
                                if (ka0Var != null) {
                                    return false;
                                }
                            } else if (!ka0Var2.equals(ka0Var)) {
                                return false;
                            }
                            ja0 ja0Var = k90Var.i;
                            ja0 ja0Var2 = this.i;
                            if (ja0Var2 == null) {
                                if (ja0Var != null) {
                                    return false;
                                }
                            } else if (!ja0Var2.equals(ja0Var)) {
                                return false;
                            }
                            o90 o90Var = k90Var.j;
                            o90 o90Var2 = this.j;
                            if (o90Var2 == null) {
                                if (o90Var != null) {
                                    return false;
                                }
                            } else if (!o90Var2.equals(o90Var)) {
                                return false;
                            }
                            List list = k90Var.k;
                            List list2 = this.k;
                            if (list2 == null) {
                                if (list != null) {
                                    return false;
                                }
                            } else if (!list2.equals(list)) {
                                return false;
                            }
                            if (this.l == k90Var.l) {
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
        ka0 ka0Var = this.h;
        if (ka0Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = ka0Var.hashCode();
        }
        int i5 = (hashCode7 ^ hashCode3) * 1000003;
        ja0 ja0Var = this.i;
        if (ja0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = ja0Var.hashCode();
        }
        int i6 = (i5 ^ hashCode4) * 1000003;
        o90 o90Var = this.j;
        if (o90Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = o90Var.hashCode();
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
        return cn9.l(sb, this.l, "}");
    }
}
