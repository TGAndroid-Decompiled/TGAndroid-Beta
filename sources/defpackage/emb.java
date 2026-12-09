package defpackage;

import java.io.IOException;
public abstract class emb extends Exception {
    public final String a;

    public emb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override
    public final String toString() {
        String str;
        String str2 = this.a;
        if (str2 != null) {
            str = k10.i("; request-id: ", str2);
        } else {
            str = "";
        }
        return k10.k(new StringBuilder(), super.toString(), str);
    }

    public emb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
