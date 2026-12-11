package defpackage;

import java.io.File;
public final class l90 {
    public final k90 a;
    public final String b;
    public final File c;

    public l90(k90 k90Var, String str, File file) {
        this.a = k90Var;
        if (str != null) {
            this.b = str;
            this.c = file;
            return;
        }
        t8d.i("Null sessionId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof l90) {
                l90 l90Var = (l90) obj;
                if (this.a.equals(l90Var.a) && this.b.equals(l90Var.b) && this.c.equals(l90Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.a + ", sessionId=" + this.b + ", reportFile=" + this.c + "}";
    }
}
