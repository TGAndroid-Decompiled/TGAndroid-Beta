package defpackage;

import java.io.IOException;
public class t73 extends IOException {
    public final int a;

    public t73(int i) {
        this.a = i;
    }

    public t73(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public t73(String str, int i) {
        super(str);
        this.a = i;
    }

    public t73(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
