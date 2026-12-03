package defpackage;
public enum rj7 implements u19 {
    UNKNOWN_OS(0),
    ANDROID(1),
    IOS(2),
    WEB(3);
    
    public final byte a;

    rj7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
