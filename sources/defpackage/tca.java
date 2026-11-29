package defpackage;
public final class tca {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final b83 e;
    public final String f;
    public final String g;

    public tca(String str, String str2, int i, long j, b83 b83Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = b83Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof tca) {
                tca tcaVar = (tca) obj;
                if (!pt5.a(this.a, tcaVar.a) || !pt5.a(this.b, tcaVar.b) || this.c != tcaVar.c || this.d != tcaVar.d || !this.e.equals(tcaVar.e) || !this.f.equals(tcaVar.f) || !pt5.a(this.g, tcaVar.g)) {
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
        return this.g.hashCode() + ht2.j((this.e.hashCode() + ((((ht2.j(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
