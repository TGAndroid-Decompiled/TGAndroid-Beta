package defpackage;

import java.io.IOException;
public class md8 extends IOException {
    public final boolean a;
    public final byte b;

    public md8(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static md8 a(String str, Exception exc) {
        return new md8(str, exc, true, 1);
    }

    public static md8 b(String str, Exception exc) {
        return new md8(str, exc, true, 4);
    }

    public static md8 c(String str) {
        return new md8(str, null, true, 8);
    }

    public static md8 d(String str) {
        return new md8(str, null, false, 1);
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
        return cyb.h(sb, this.b, "}");
    }
}
