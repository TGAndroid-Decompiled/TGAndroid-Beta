package defpackage;
public enum eu3 implements jj {
    ED256(-260),
    ED512(-261),
    ED25519(-8),
    ES256(-7),
    ECDH_HKDF_256(-25),
    ES384(-35),
    ES512(-36);
    
    public final short a;

    eu3(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
