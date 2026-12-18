package defpackage;
public final class fra {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final ua3 e;
    public final String f;
    public final String g;

    public fra(String str, String str2, int i, long j, ua3 ua3Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = ua3Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fra) {
                fra fraVar = (fra) obj;
                if (!j36.a(this.a, fraVar.a) || !j36.a(this.b, fraVar.b) || this.c != fraVar.c || this.d != fraVar.d || !this.e.equals(fraVar.e) || !this.f.equals(fraVar.f) || !j36.a(this.g, fraVar.g)) {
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
        return this.g.hashCode() + xv2.k((this.e.hashCode() + ((((xv2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
