package defpackage;
public enum cm7 implements r59 {
    UNKNOWN(0),
    DATA_MESSAGE(1),
    TOPIC(2),
    DISPLAY_NOTIFICATION(3);
    
    public final byte a;

    cm7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
