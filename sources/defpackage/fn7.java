package defpackage;
public enum fn7 implements u69 {
    UNKNOWN(0),
    DATA_MESSAGE(1),
    TOPIC(2),
    DISPLAY_NOTIFICATION(3);
    
    public final byte a;

    fn7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
