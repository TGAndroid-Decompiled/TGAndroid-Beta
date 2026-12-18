package defpackage;

import java.io.IOException;
public class lb3 extends IOException {
    public final int a;

    public lb3(int i) {
        this.a = i;
    }

    public lb3(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public lb3(String str, int i) {
        super(str);
        this.a = i;
    }

    public lb3(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
