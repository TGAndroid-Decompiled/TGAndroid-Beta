package defpackage;

import java.io.File;
public final class aa0 {
    public final z90 a;
    public final String b;
    public final File c;

    public aa0(z90 z90Var, String str, File file) {
        this.a = z90Var;
        if (str != null) {
            this.b = str;
            this.c = file;
            return;
        }
        scg.i("Null sessionId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof aa0) {
                aa0 aa0Var = (aa0) obj;
                if (this.a.equals(aa0Var.a) && this.b.equals(aa0Var.b) && this.c.equals(aa0Var.c)) {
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
