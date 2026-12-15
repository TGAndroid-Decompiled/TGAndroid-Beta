package defpackage;
public enum dm7 implements t59 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    dm7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
