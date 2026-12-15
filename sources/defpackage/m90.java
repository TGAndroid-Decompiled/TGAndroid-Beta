package defpackage;

import java.io.File;
public final class m90 {
    public final l90 a;
    public final String b;
    public final File c;

    public m90(l90 l90Var, String str, File file) {
        this.a = l90Var;
        if (str != null) {
            this.b = str;
            this.c = file;
            return;
        }
        oad.f("Null sessionId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof m90) {
                m90 m90Var = (m90) obj;
                if (this.a.equals(m90Var.a) && this.b.equals(m90Var.b) && this.c.equals(m90Var.c)) {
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
