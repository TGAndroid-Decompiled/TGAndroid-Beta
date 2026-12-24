package defpackage;
public enum gn7 implements n79 {
    UNKNOWN(0),
    DATA_MESSAGE(1),
    TOPIC(2),
    DISPLAY_NOTIFICATION(3);
    
    public final byte a;

    gn7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
