package defpackage;
public enum dm7 implements r59 {
    UNKNOWN_OS(0),
    ANDROID(1),
    IOS(2),
    WEB(3);
    
    public final byte a;

    dm7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
