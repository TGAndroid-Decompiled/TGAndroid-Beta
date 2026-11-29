package defpackage;
public enum oh7 implements az8 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    oh7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
