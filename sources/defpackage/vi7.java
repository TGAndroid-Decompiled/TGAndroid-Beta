package defpackage;
public enum vi7 implements a19 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    vi7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
