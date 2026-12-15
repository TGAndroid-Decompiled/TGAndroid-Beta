package defpackage;

import java.io.IOException;
public abstract class lnb extends Exception {
    public final String a;

    public lnb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override
    public final String toString() {
        String str;
        String str2 = this.a;
        if (str2 != null) {
            str = o40.j("; request-id: ", str2);
        } else {
            str = "";
        }
        return o40.l(new StringBuilder(), super.toString(), str);
    }

    public lnb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
