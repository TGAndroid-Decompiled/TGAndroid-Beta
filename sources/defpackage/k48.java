package defpackage;

import java.io.IOException;
public class k48 extends IOException {
    public final boolean a;
    public final byte b;

    public k48(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static k48 a(String str, Exception exc) {
        return new k48(str, exc, true, 1);
    }

    public static k48 b(String str, Exception exc) {
        return new k48(str, exc, true, 4);
    }

    public static k48 c(String str) {
        return new k48(str, null, true, 8);
    }

    public static k48 d(String str) {
        return new k48(str, null, false, 1);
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
        return loa.l(sb, this.b, "}");
    }
}
