package defpackage;
public final class sha {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final a93 e;
    public final String f;
    public final String g;

    public sha(String str, String str2, int i, long j, a93 a93Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = a93Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof sha) {
                sha shaVar = (sha) obj;
                if (!fx5.a(this.a, shaVar.a) || !fx5.a(this.b, shaVar.b) || this.c != shaVar.c || this.d != shaVar.d || !this.e.equals(shaVar.e) || !this.f.equals(shaVar.f) || !fx5.a(this.g, shaVar.g)) {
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
        return this.g.hashCode() + ku2.i((this.e.hashCode() + ((((ku2.i(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
