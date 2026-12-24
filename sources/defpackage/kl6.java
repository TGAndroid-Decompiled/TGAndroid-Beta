package defpackage;
public enum kl6 implements n79 {
    REASON_UNKNOWN(0),
    MESSAGE_TOO_OLD(1),
    CACHE_FULL(2),
    PAYLOAD_TOO_BIG(3),
    MAX_RETRIES_REACHED(4),
    INVALID_PAYLOD(5),
    SERVER_ERROR(6);
    
    public final byte a;

    kl6(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
