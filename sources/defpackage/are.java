package defpackage;
public enum are implements fid {
    TYPE_UNKNOWN(0),
    TYPE_THIN(1),
    TYPE_THICK(2),
    TYPE_GMV(3);
    
    public final byte a;

    are(int i) {
        this.a = i;
    }

    @Override
    public final int zza() {
        return this.a;
    }
}
