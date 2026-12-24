package defpackage;
public final class ela {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final j93 e;
    public final String f;
    public final String g;

    public ela(String str, String str2, int i, long j, j93 j93Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = j93Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ela) {
                ela elaVar = (ela) obj;
                if (!ry5.a(this.a, elaVar.a) || !ry5.a(this.b, elaVar.b) || this.c != elaVar.c || this.d != elaVar.d || !this.e.equals(elaVar.e) || !this.f.equals(elaVar.f) || !ry5.a(this.g, elaVar.g)) {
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
        return this.g.hashCode() + xu2.h((this.e.hashCode() + ((((xu2.h(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
