package defpackage;

import java.util.ArrayList;
public abstract class u71 extends ka {
    public final byte d;
    public final ArrayList e = new ArrayList();

    public u71(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final int d(int i) {
        return ((b81) this.e.get(i)).a;
    }
}
