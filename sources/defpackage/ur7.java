package defpackage;
public enum ur7 implements lc9 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    ur7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
