package defpackage;

import java.io.IOException;
public class o48 extends IOException {
    public final boolean a;
    public final byte b;

    public o48(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static o48 a(String str, Exception exc) {
        return new o48(str, exc, true, 1);
    }

    public static o48 b(String str, Exception exc) {
        return new o48(str, exc, true, 4);
    }

    public static o48 c(String str) {
        return new o48(str, null, true, 8);
    }

    public static o48 d(String str) {
        return new o48(str, null, false, 1);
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
        return io9.k(sb, this.b, "}");
    }
}
