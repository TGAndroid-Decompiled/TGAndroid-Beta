package defpackage;

import java.io.File;
public final class va0 {
    public final ua0 a;
    public final String b;
    public final File c;

    public va0(ua0 ua0Var, String str, File file) {
        this.a = ua0Var;
        if (str != null) {
            this.b = str;
            this.c = file;
            return;
        }
        yaf.i("Null sessionId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof va0) {
                va0 va0Var = (va0) obj;
                if (this.a.equals(va0Var.a) && this.b.equals(va0Var.b) && this.c.equals(va0Var.c)) {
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
