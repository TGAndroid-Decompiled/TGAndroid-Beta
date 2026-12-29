package defpackage;
public final class aka {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final u83 e;
    public final String f;
    public final String g;

    public aka(String str, String str2, int i, long j, u83 u83Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = u83Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof aka) {
                aka akaVar = (aka) obj;
                if (!vy5.a(this.a, akaVar.a) || !vy5.a(this.b, akaVar.b) || this.c != akaVar.c || this.d != akaVar.d || !this.e.equals(akaVar.e) || !this.f.equals(akaVar.f) || !vy5.a(this.g, akaVar.g)) {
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
        return this.g.hashCode() + eu2.k((this.e.hashCode() + ((((eu2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
