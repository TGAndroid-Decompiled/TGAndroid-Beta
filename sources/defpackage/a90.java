package defpackage;

import java.io.File;
public final class a90 {
    public final z80 a;
    public final String b;
    public final File c;

    public a90(z80 z80Var, String str, File file) {
        this.a = z80Var;
        if (str != null) {
            this.b = str;
            this.c = file;
            return;
        }
        h7d.j("Null sessionId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a90) {
                a90 a90Var = (a90) obj;
                if (this.a.equals(a90Var.a) && this.b.equals(a90Var.b) && this.c.equals(a90Var.c)) {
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
