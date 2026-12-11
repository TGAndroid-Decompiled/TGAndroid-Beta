package defpackage;

import java.util.ArrayList;
public abstract class r81 extends na {
    public final byte d;
    public final ArrayList e = new ArrayList();

    public r81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final int d(int i) {
        return ((z81) this.e.get(i)).a;
    }
}
