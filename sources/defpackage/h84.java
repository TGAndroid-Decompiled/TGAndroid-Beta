package defpackage;
public enum h84 implements qy7 {
    EVENT_TYPE_UNKNOWN(0),
    SESSION_START(1);
    
    public final boolean a;

    h84(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a ? 1 : 0;
    }
}
