package defpackage;
public final class nfa {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final t83 e;
    public final String f;
    public final String g;

    public nfa(String str, String str2, int i, long j, t83 t83Var, String str3, String str4) {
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
            if (obj instanceof nfa) {
                nfa nfaVar = (nfa) obj;
                if (!qv5.a(this.a, nfaVar.a) || !qv5.a(this.b, nfaVar.b) || this.c != nfaVar.c || this.d != nfaVar.d || !this.e.equals(nfaVar.e) || !this.f.equals(nfaVar.f) || !qv5.a(this.g, nfaVar.g)) {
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
        return this.g.hashCode() + zt2.i((this.e.hashCode() + ((((zt2.i(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
