package defpackage;

import java.util.ArrayList;
public abstract class l91 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    public l91(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final int d(int i) {
        return ((t91) this.e.get(i)).a;
    }
}
