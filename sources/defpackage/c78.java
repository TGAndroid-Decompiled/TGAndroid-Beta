package defpackage;

import java.io.IOException;
public class c78 extends IOException {
    public final boolean a;
    public final byte b;

    public c78(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static c78 a(String str, Exception exc) {
        return new c78(str, exc, true, 1);
    }

    public static c78 b(String str, Exception exc) {
        return new c78(str, exc, true, 4);
    }

    public static c78 c(String str) {
        return new c78(str, null, true, 8);
    }

    public static c78 d(String str) {
        return new c78(str, null, false, 1);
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
        return emb.k(sb, this.b, "}");
    }
}
