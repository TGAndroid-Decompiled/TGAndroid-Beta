package defpackage;
public enum sg7 implements ry8 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    sg7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
