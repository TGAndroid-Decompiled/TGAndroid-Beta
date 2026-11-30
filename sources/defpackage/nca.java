package defpackage;
public final class nca {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final c73 e;
    public final String f;
    public final String g;

    public nca(String str, String str2, int i, long j, c73 c73Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = c73Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nca) {
                nca ncaVar = (nca) obj;
                if (!us5.a(this.a, ncaVar.a) || !us5.a(this.b, ncaVar.b) || this.c != ncaVar.c || this.d != ncaVar.d || !this.e.equals(ncaVar.e) || !this.f.equals(ncaVar.f) || !us5.a(this.g, ncaVar.g)) {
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
        return this.g.hashCode() + ks2.j((this.e.hashCode() + ((((ks2.j(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
