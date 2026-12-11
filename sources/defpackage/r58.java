package defpackage;

import java.io.IOException;
public class r58 extends IOException {
    public final boolean a;
    public final byte b;

    public r58(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static r58 a(String str, Exception exc) {
        return new r58(str, exc, true, 1);
    }

    public static r58 b(String str, Exception exc) {
        return new r58(str, exc, true, 4);
    }

    public static r58 c(String str) {
        return new r58(str, null, true, 8);
    }

    public static r58 d(String str) {
        return new r58(str, null, false, 1);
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
        return gp9.l(sb, this.b, "}");
    }
}
