package defpackage;
public enum dt7 implements zd9 {
    UNKNOWN(0),
    DATA_MESSAGE(1),
    TOPIC(2),
    DISPLAY_NOTIFICATION(3);
    
    public final byte a;

    dt7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
