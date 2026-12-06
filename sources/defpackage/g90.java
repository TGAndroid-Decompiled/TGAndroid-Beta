package defpackage;

import java.io.File;
public final class g90 {
    public final f90 a;
    public final String b;
    public final File c;

    public g90(f90 f90Var, String str, File file) {
        this.a = f90Var;
        if (str != null) {
            this.b = str;
            this.c = file;
            return;
        }
        i8d.i("Null sessionId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof g90) {
                g90 g90Var = (g90) obj;
                if (this.a.equals(g90Var.a) && this.b.equals(g90Var.b) && this.c.equals(g90Var.c)) {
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
