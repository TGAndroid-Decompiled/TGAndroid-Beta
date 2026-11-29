package defpackage;

import java.io.File;
public final class d90 {
    public final c90 a;
    public final String b;
    public final File c;

    public d90(c90 c90Var, String str, File file) {
        this.a = c90Var;
        if (str != null) {
            this.b = str;
            this.c = file;
            return;
        }
        w3d.j("Null sessionId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof d90) {
                d90 d90Var = (d90) obj;
                if (this.a.equals(d90Var.a) && this.b.equals(d90Var.b) && this.c.equals(d90Var.c)) {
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
