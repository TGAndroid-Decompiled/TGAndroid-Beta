package defpackage;
public enum dk7 implements c39 {
    UNKNOWN_OS(0),
    ANDROID(1),
    IOS(2),
    WEB(3);
    
    public final byte a;

    dk7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
