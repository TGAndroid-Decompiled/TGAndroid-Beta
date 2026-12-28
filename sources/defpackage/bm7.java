package defpackage;
public enum bm7 implements c59 {
    UNKNOWN_OS(0),
    ANDROID(1),
    IOS(2),
    WEB(3);
    
    public final byte a;

    bm7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
