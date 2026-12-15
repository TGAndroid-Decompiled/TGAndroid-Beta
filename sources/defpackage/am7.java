package defpackage;
public enum am7 implements q59 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    am7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
