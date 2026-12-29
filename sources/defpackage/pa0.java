package defpackage;

import java.util.List;
public final class pa0 extends x13 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final qa0 g;
    public final pb0 h;
    public final ob0 i;
    public final ta0 j;
    public final List k;
    public final int l;

    public pa0(String str, String str2, String str3, long j, Long l, boolean z, qa0 qa0Var, pb0 pb0Var, ob0 ob0Var, ta0 ta0Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = qa0Var;
        this.h = pb0Var;
        this.i = ob0Var;
        this.j = ta0Var;
        this.k = list;
        this.l = i;
    }

    public final oa0 a() {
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
                pa0 pa0Var = (pa0) ((x13) obj);
                if (this.a.equals(pa0Var.a) && this.b.equals(pa0Var.b)) {
                    String str = pa0Var.c;
                    String str2 = this.c;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    if (this.d == pa0Var.d) {
                        Long l = pa0Var.e;
                        Long l2 = this.e;
                        if (l2 == null) {
                            if (l != null) {
                                return false;
                            }
                        } else if (!l2.equals(l)) {
                            return false;
                        }
                        if (this.f == pa0Var.f && this.g.equals(pa0Var.g)) {
                            pb0 pb0Var = pa0Var.h;
                            pb0 pb0Var2 = this.h;
                            if (pb0Var2 == null) {
                                if (pb0Var != null) {
                                    return false;
                                }
                            } else if (!pb0Var2.equals(pb0Var)) {
                                return false;
                            }
                            ob0 ob0Var = pa0Var.i;
                            ob0 ob0Var2 = this.i;
                            if (ob0Var2 == null) {
                                if (ob0Var != null) {
                                    return false;
                                }
                            } else if (!ob0Var2.equals(ob0Var)) {
                                return false;
                            }
                            ta0 ta0Var = pa0Var.j;
                            ta0 ta0Var2 = this.j;
                            if (ta0Var2 == null) {
                                if (ta0Var != null) {
                                    return false;
                                }
                            } else if (!ta0Var2.equals(ta0Var)) {
                                return false;
                            }
                            List list = pa0Var.k;
                            List list2 = this.k;
                            if (list2 == null) {
                                if (list != null) {
                                    return false;
                                }
                            } else if (!list2.equals(list)) {
                                return false;
                            }
                            if (this.l == pa0Var.l) {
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
        pb0 pb0Var = this.h;
        if (pb0Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = pb0Var.hashCode();
        }
        int i5 = (hashCode7 ^ hashCode3) * 1000003;
        ob0 ob0Var = this.i;
        if (ob0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = ob0Var.hashCode();
        }
        int i6 = (i5 ^ hashCode4) * 1000003;
        ta0 ta0Var = this.j;
        if (ta0Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = ta0Var.hashCode();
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
        return mob.k(sb, this.l, "}");
    }
}
