package defpackage;
public enum pl7 implements w49 {
    UNKNOWN_OS(0),
    ANDROID(1),
    IOS(2),
    WEB(3);
    
    public final byte a;

    pl7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
