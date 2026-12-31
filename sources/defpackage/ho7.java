package defpackage;

import java.io.IOException;
public final class ho7 extends Exception {
    public final int a;

    public ho7(String str) {
        super(str);
        this.a = 13;
    }

    public ho7(String str, IOException iOException) {
        super(str, iOException);
        this.a = 29;
    }
}
