package defpackage;
public final class mfa {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final s83 e;
    public final String f;
    public final String g;

    public mfa(String str, String str2, int i, long j, s83 s83Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = s83Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof mfa) {
                mfa mfaVar = (mfa) obj;
                if (!ov5.a(this.a, mfaVar.a) || !ov5.a(this.b, mfaVar.b) || this.c != mfaVar.c || this.d != mfaVar.d || !this.e.equals(mfaVar.e) || !this.f.equals(mfaVar.f) || !ov5.a(this.g, mfaVar.g)) {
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
        return this.g.hashCode() + wt2.j((this.e.hashCode() + ((((wt2.j(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
