package defpackage;
public enum bm7 implements r59 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    bm7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
