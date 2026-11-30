package defpackage;
public final class tda {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final f73 e;
    public final String f;
    public final String g;

    public tda(String str, String str2, int i, long j, f73 f73Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = f73Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof tda) {
                tda tdaVar = (tda) obj;
                if (!xt5.a(this.a, tdaVar.a) || !xt5.a(this.b, tdaVar.b) || this.c != tdaVar.c || this.d != tdaVar.d || !this.e.equals(tdaVar.e) || !this.f.equals(tdaVar.f) || !xt5.a(this.g, tdaVar.g)) {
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
        return this.g.hashCode() + ls2.j((this.e.hashCode() + ((((ls2.j(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
