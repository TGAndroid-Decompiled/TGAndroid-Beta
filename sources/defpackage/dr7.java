package defpackage;

import java.io.IOException;
public final class dr7 extends Exception {
    public final int a;

    public dr7(String str) {
        super(str);
        this.a = 13;
    }

    public dr7(String str, IOException iOException) {
        super(str, iOException);
        this.a = 29;
    }
}
