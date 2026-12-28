package defpackage;
public final class gia {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final t83 e;
    public final String f;
    public final String g;

    public gia(String str, String str2, int i, long j, t83 t83Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = t83Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gia) {
                gia giaVar = (gia) obj;
                if (!uy5.a(this.a, giaVar.a) || !uy5.a(this.b, giaVar.b) || this.c != giaVar.c || this.d != giaVar.d || !this.e.equals(giaVar.e) || !this.f.equals(giaVar.f) || !uy5.a(this.g, giaVar.g)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.d;
        return this.g.hashCode() + du2.k((this.e.hashCode() + ((((du2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
