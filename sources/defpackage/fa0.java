package defpackage;

import java.io.File;
public final class fa0 {
    public final ea0 a;
    public final String b;
    public final File c;

    public fa0(ea0 ea0Var, String str, File file) {
        this.a = ea0Var;
        if (str != null) {
            this.b = str;
            this.c = file;
            return;
        }
        i3g.j("Null sessionId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof fa0) {
                fa0 fa0Var = (fa0) obj;
                if (this.a.equals(fa0Var.a) && this.b.equals(fa0Var.b) && this.c.equals(fa0Var.c)) {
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
