package defpackage;
public enum en7 implements u69 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    en7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
