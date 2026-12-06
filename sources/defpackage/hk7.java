package defpackage;
public enum hk7 implements l39 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    hk7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
