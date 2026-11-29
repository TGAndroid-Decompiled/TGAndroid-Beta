package defpackage;

import java.util.ArrayList;
public abstract class i81 extends la {
    public final byte d;
    public final ArrayList e = new ArrayList();

    public i81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final int d(int i) {
        return ((q81) this.e.get(i)).a;
    }
}
