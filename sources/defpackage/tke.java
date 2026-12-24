package defpackage;
public enum tke implements d7f {
    FORMAT_UNKNOWN(0),
    FORMAT_LUMINANCE(1),
    FORMAT_RGB8(2),
    FORMAT_MONOCHROME(3);
    
    public final byte a;

    tke(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + tke.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
