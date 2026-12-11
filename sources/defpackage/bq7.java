package defpackage;

import java.io.IOException;
public final class bq7 extends Exception {
    public final int a;

    public bq7(String str) {
        super(str);
        this.a = 13;
    }

    public bq7(String str, IOException iOException) {
        super(str, iOException);
        this.a = 29;
    }
}
