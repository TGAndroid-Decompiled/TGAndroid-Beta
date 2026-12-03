package defpackage;

import java.io.IOException;
public class f38 extends IOException {
    public final boolean a;
    public final byte b;

    public f38(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static f38 a(String str, Exception exc) {
        return new f38(str, exc, true, 1);
    }

    public static f38 b(String str, Exception exc) {
        return new f38(str, exc, true, 4);
    }

    public static f38 c(String str) {
        return new f38(str, null, true, 8);
    }

    public static f38 d(String str) {
        return new f38(str, null, false, 1);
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
        return cn9.l(sb, this.b, "}");
    }
}
