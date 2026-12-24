package defpackage;
public enum i93 implements wz7 {
    COLLECTION_UNKNOWN(0),
    COLLECTION_SDK_NOT_INSTALLED(1),
    COLLECTION_ENABLED(2),
    COLLECTION_DISABLED(3),
    COLLECTION_DISABLED_REMOTE(4),
    COLLECTION_SAMPLED(5);
    
    public final byte a;

    i93(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
