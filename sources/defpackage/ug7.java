package defpackage;
public enum ug7 implements ry8 {
    UNKNOWN_OS(0),
    ANDROID(1),
    IOS(2),
    WEB(3);
    
    public final byte a;

    ug7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
