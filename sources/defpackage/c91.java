package defpackage;

import java.util.ArrayList;
public abstract class c91 extends ma {
    public final byte d;
    public final ArrayList e = new ArrayList();

    public c91(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final int d(int i) {
        return ((j91) this.e.get(i)).a;
    }
}
