package defpackage;
public enum cse implements hjd {
    TYPE_UNKNOWN(0),
    TYPE_THIN(1),
    TYPE_THICK(2),
    TYPE_GMV(3);
    
    public final byte a;

    cse(int i) {
        this.a = i;
    }

    @Override
    public final int zza() {
        return this.a;
    }
}
