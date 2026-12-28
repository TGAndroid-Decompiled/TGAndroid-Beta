package defpackage;

import java.util.ArrayList;
public abstract class b91 extends ma {
    public final byte d;
    public final ArrayList e = new ArrayList();

    public b91(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final int d(int i) {
        return ((i91) this.e.get(i)).a;
    }
}
