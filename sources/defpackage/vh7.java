package defpackage;
public enum vh7 implements a09 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    vh7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
