package defpackage;
public enum gt7 implements de9 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    gt7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
