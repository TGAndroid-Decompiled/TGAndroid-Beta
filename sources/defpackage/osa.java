package defpackage;
public final class osa {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final qb3 e;
    public final String f;
    public final String g;

    public osa(String str, String str2, int i, long j, qb3 qb3Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = qb3Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof osa) {
                osa osaVar = (osa) obj;
                if (!i46.a(this.a, osaVar.a) || !i46.a(this.b, osaVar.b) || this.c != osaVar.c || this.d != osaVar.d || !this.e.equals(osaVar.e) || !this.f.equals(osaVar.f) || !i46.a(this.g, osaVar.g)) {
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
        return this.g.hashCode() + sw2.k((this.e.hashCode() + ((((sw2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
