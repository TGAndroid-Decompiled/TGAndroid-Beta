package defpackage;
public enum cl7 implements l49 {
    UNKNOWN_OS(0),
    ANDROID(1),
    IOS(2),
    WEB(3);
    
    public final byte a;

    cl7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
