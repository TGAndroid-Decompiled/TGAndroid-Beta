package defpackage;
public final class h06 extends lic {
    public final Object b;
    public boolean c;

    public h06(Object obj) {
        super((byte) 0);
        this.b = obj;
    }

    @Override
    public final boolean hasNext() {
        return !this.c;
    }

    @Override
    public final Object next() {
        if (!this.c) {
            this.c = true;
            return this.b;
        }
        pb5.o();
        return null;
    }
}
