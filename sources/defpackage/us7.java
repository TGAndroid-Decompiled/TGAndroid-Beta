package defpackage;
public enum us7 implements dd9 {
    UNKNOWN_OS(0),
    ANDROID(1),
    IOS(2),
    WEB(3);
    
    public final byte a;

    us7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
