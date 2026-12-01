package defpackage;
public final class s3a {
    public final v3a a;
    public final v3a b;

    public s3a(v3a v3aVar, v3a v3aVar2) {
        this.a = v3aVar;
        this.b = v3aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && s3a.class == obj.getClass()) {
                s3a s3aVar = (s3a) obj;
                if (this.a.equals(s3aVar.a) && this.b.equals(s3aVar.b)) {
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
        v3a v3aVar = this.a;
        sb.append(v3aVar);
        v3a v3aVar2 = this.b;
        if (v3aVar.equals(v3aVar2)) {
            str = "";
        } else {
            str = ", " + v3aVar2;
        }
        return m00.k(sb, str, "]");
    }
}
