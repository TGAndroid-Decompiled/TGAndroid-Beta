package defpackage;
public enum ct7 implements zd9 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    ct7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
