package defpackage;

import java.io.IOException;
public class aa3 extends IOException {
    public final int a;

    public aa3(int i) {
        this.a = i;
    }

    public aa3(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public aa3(String str, int i) {
        super(str);
        this.a = i;
    }

    public aa3(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
