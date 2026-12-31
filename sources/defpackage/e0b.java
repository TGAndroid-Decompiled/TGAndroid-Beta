package defpackage;

import j$.util.Objects;
public final class e0b {
    public final long a;
    public final int b;

    public e0b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static e0b a(int i, long j) {
        return new e0b(j, i);
    }

    public static e0b b(z77 z77Var) {
        if (z77Var == null) {
            return null;
        }
        fac facVar = z77Var.k;
        if (facVar != null && ((facVar.isThreadMessage || z77Var.y3()) && z77Var.k.fwd_from != null)) {
            return new e0b(z77Var.d1(), z77Var.k.fwd_from.saved_from_msg_id);
        }
        return new e0b(z77.E0(z77Var.k), z77Var.j1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e0b) {
            e0b e0bVar = (e0b) obj;
            if (e0bVar.a == this.a && e0bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
