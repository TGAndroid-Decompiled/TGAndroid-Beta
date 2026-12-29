package defpackage;

import java.io.IOException;
public class u88 extends IOException {
    public final boolean a;
    public final byte b;

    public u88(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static u88 a(String str, Exception exc) {
        return new u88(str, exc, true, 1);
    }

    public static u88 b(String str, Exception exc) {
        return new u88(str, exc, true, 4);
    }

    public static u88 c(String str) {
        return new u88(str, null, true, 8);
    }

    public static u88 d(String str) {
        return new u88(str, null, false, 1);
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
        return mob.k(sb, this.b, "}");
    }
}
