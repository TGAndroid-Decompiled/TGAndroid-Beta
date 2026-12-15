package defpackage;
public abstract class qk2 extends k38 {
    public abstract int j();

    public final int k(int i) {
        int size = ((m29) this).c.size();
        int j = j();
        if (i < j) {
            return ((size - (j << 1)) - ((j - i) - 1)) - 1;
        }
        int i2 = size - j;
        if (i >= i2) {
            return i - i2;
        }
        return i - j;
    }
}
