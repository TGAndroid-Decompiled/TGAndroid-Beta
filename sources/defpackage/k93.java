package defpackage;

import java.io.IOException;
public class k93 extends IOException {
    public final int a;

    public k93(int i) {
        this.a = i;
    }

    public k93(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public k93(String str, int i) {
        super(str);
        this.a = i;
    }

    public k93(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
