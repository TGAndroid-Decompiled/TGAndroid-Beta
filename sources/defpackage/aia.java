package defpackage;
public final class aia {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final c93 e;
    public final String f;
    public final String g;

    public aia(String str, String str2, int i, long j, c93 c93Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = c93Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof aia) {
                aia aiaVar = (aia) obj;
                if (!hx5.a(this.a, aiaVar.a) || !hx5.a(this.b, aiaVar.b) || this.c != aiaVar.c || this.d != aiaVar.d || !this.e.equals(aiaVar.e) || !this.f.equals(aiaVar.f) || !hx5.a(this.g, aiaVar.g)) {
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
        return this.g.hashCode() + lu2.i((this.e.hashCode() + ((((lu2.i(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
