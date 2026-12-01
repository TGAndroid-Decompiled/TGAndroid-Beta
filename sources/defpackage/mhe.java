package defpackage;
public enum mhe {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4);
    
    public final byte a;

    mhe(int i) {
        this.a = i;
    }
}
