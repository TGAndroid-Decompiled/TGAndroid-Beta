package defpackage;

import java.io.IOException;
public class l18 extends IOException {
    public final boolean a;
    public final byte b;

    public l18(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static l18 a(String str, Exception exc) {
        return new l18(str, exc, true, 1);
    }

    public static l18 b(String str, Exception exc) {
        return new l18(str, exc, true, 4);
    }

    public static l18 c(String str) {
        return new l18(str, null, true, 8);
    }

    public static l18 d(String str) {
        return new l18(str, null, false, 1);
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
        return jl9.k(sb, this.b, "}");
    }
}
