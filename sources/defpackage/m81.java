package defpackage;

import java.util.ArrayList;
public abstract class m81 extends na {
    public final byte d;
    public final ArrayList e = new ArrayList();

    public m81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final int d(int i) {
        return ((t81) this.e.get(i)).a;
    }
}
