package defpackage;

import java.io.File;
public final class n80 {
    public final m80 a;
    public final String b;
    public final File c;

    public n80(m80 m80Var, String str, File file) {
        this.a = m80Var;
        if (str != null) {
            this.b = str;
            this.c = file;
            return;
        }
        u5d.j("Null sessionId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof n80) {
                n80 n80Var = (n80) obj;
                if (this.a.equals(n80Var.a) && this.b.equals(n80Var.b) && this.c.equals(n80Var.c)) {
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
