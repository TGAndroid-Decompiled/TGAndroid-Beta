package defpackage;

import java.io.IOException;
public class m28 extends IOException {
    public final boolean a;
    public final byte b;

    public m28(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static m28 a(String str, Exception exc) {
        return new m28(str, exc, true, 1);
    }

    public static m28 b(String str, Exception exc) {
        return new m28(str, exc, true, 4);
    }

    public static m28 c(String str) {
        return new m28(str, null, true, 8);
    }

    public static m28 d(String str) {
        return new m28(str, null, false, 1);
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
        return jm9.k(sb, this.b, "}");
    }
}
