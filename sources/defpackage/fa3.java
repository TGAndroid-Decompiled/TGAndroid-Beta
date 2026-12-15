package defpackage;

import java.io.IOException;
public class fa3 extends IOException {
    public final int a;

    public fa3(int i) {
        this.a = i;
    }

    public fa3(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public fa3(String str, int i) {
        super(str);
        this.a = i;
    }

    public fa3(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
