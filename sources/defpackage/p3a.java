package defpackage;
public final class p3a {
    public final s3a a;
    public final s3a b;

    public p3a(s3a s3aVar, s3a s3aVar2) {
        this.a = s3aVar;
        this.b = s3aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && p3a.class == obj.getClass()) {
                p3a p3aVar = (p3a) obj;
                if (this.a.equals(p3aVar.a) && this.b.equals(p3aVar.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        s3a s3aVar = this.a;
        sb.append(s3aVar);
        s3a s3aVar2 = this.b;
        if (s3aVar.equals(s3aVar2)) {
            str = "";
        } else {
            str = ", " + s3aVar2;
        }
        return m00.k(sb, str, "]");
    }
}
