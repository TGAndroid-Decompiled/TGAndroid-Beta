package defpackage;
public enum ck7 implements c39 {
    UNKNOWN(0),
    DATA_MESSAGE(1),
    TOPIC(2),
    DISPLAY_NOTIFICATION(3);
    
    public final byte a;

    ck7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
