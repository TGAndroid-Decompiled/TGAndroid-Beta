package defpackage;
public final class fha {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final x83 e;
    public final String f;
    public final String g;

    public fha(String str, String str2, int i, long j, x83 x83Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = x83Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fha) {
                fha fhaVar = (fha) obj;
                if (!dw5.a(this.a, fhaVar.a) || !dw5.a(this.b, fhaVar.b) || this.c != fhaVar.c || this.d != fhaVar.d || !this.e.equals(fhaVar.e) || !this.f.equals(fhaVar.f) || !dw5.a(this.g, fhaVar.g)) {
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
        return this.g.hashCode() + gu2.i((this.e.hashCode() + ((((gu2.i(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
