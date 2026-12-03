package defpackage;

import java.io.IOException;
public class g38 extends IOException {
    public final boolean a;
    public final byte b;

    public g38(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static g38 a(String str, Exception exc) {
        return new g38(str, exc, true, 1);
    }

    public static g38 b(String str, Exception exc) {
        return new g38(str, exc, true, 4);
    }

    public static g38 c(String str) {
        return new g38(str, null, true, 8);
    }

    public static g38 d(String str) {
        return new g38(str, null, false, 1);
    }

    @Override
    public String getMessage() {
        String str;
        String message = super.getMessage();
        if (message != null) {
            str = message.concat(" ");
        } else {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return ep9.k(sb, this.b, "}");
    }
}
