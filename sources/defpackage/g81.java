package defpackage;

import java.util.ArrayList;
public abstract class g81 extends la {
    public final byte d;
    public final ArrayList e = new ArrayList();

    public g81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final int d(int i) {
        return ((n81) this.e.get(i)).a;
    }
}
