package defpackage;

import java.io.IOException;
public class q08 extends IOException {
    public final boolean a;
    public final byte b;

    public q08(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static q08 a(String str, Exception exc) {
        return new q08(str, exc, true, 1);
    }

    public static q08 b(String str, Exception exc) {
        return new q08(str, exc, true, 4);
    }

    public static q08 c(String str) {
        return new q08(str, null, true, 8);
    }

    public static q08 d(String str) {
        return new q08(str, null, false, 1);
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
        return mk9.l(sb, this.b, "}");
    }
}
