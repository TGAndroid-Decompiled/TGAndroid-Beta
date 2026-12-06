package defpackage;

import java.util.List;
public final class q90 extends c23 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final r90 g;
    public final qa0 h;
    public final pa0 i;
    public final u90 j;
    public final List k;
    public final int l;

    public q90(String str, String str2, String str3, long j, Long l, boolean z, r90 r90Var, qa0 qa0Var, pa0 pa0Var, u90 u90Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = r90Var;
        this.h = qa0Var;
        this.i = pa0Var;
        this.j = u90Var;
        this.k = list;
        this.l = i;
    }

    public final p90 a() {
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
            if (obj instanceof c23) {
                q90 q90Var = (q90) ((c23) obj);
                if (this.a.equals(q90Var.a) && this.b.equals(q90Var.b)) {
                    String str = q90Var.c;
                    String str2 = this.c;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    if (this.d == q90Var.d) {
                        Long l = q90Var.e;
                        Long l2 = this.e;
                        if (l2 == null) {
                            if (l != null) {
                                return false;
                            }
                        } else if (!l2.equals(l)) {
                            return false;
                        }
                        if (this.f == q90Var.f && this.g.equals(q90Var.g)) {
                            qa0 qa0Var = q90Var.h;
                            qa0 qa0Var2 = this.h;
                            if (qa0Var2 == null) {
                                if (qa0Var != null) {
                                    return false;
                                }
                            } else if (!qa0Var2.equals(qa0Var)) {
                                return false;
                            }
                            pa0 pa0Var = q90Var.i;
                            pa0 pa0Var2 = this.i;
                            if (pa0Var2 == null) {
                                if (pa0Var != null) {
                                    return false;
                                }
                            } else if (!pa0Var2.equals(pa0Var)) {
                                return false;
                            }
                            u90 u90Var = q90Var.j;
                            u90 u90Var2 = this.j;
                            if (u90Var2 == null) {
                                if (u90Var != null) {
                                    return false;
                                }
                            } else if (!u90Var2.equals(u90Var)) {
                                return false;
                            }
                            List list = q90Var.k;
                            List list2 = this.k;
                            if (list2 == null) {
                                if (list != null) {
                                    return false;
                                }
                            } else if (!list2.equals(list)) {
                                return false;
                            }
                            if (this.l == q90Var.l) {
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
        qa0 qa0Var = this.h;
        if (qa0Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = qa0Var.hashCode();
        }
        int i5 = (hashCode7 ^ hashCode3) * 1000003;
        pa0 pa0Var = this.i;
        if (pa0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = pa0Var.hashCode();
        }
        int i6 = (i5 ^ hashCode4) * 1000003;
        u90 u90Var = this.j;
        if (u90Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = u90Var.hashCode();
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
        return to9.l(sb, this.l, "}");
    }
}
