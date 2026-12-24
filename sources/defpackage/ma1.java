package defpackage;

import java.util.ArrayList;
public abstract class ma1 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    public ma1(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final int d(int i) {
        return ((ta1) this.e.get(i)).a;
    }
}
