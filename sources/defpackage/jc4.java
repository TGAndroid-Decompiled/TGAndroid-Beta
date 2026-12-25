package defpackage;
public enum jc4 implements v58 {
    EVENT_TYPE_UNKNOWN(0),
    SESSION_START(1);
    
    public final boolean a;

    jc4(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a ? 1 : 0;
    }
}
