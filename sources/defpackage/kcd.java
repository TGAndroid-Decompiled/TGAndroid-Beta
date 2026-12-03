package defpackage;
public final class kcd extends ycd {
    public final byte b = 0;
    public final Object c;

    public kcd(lcd lcdVar, lcd lcdVar2) {
        super(lcdVar2);
        this.c = lcdVar;
    }

    @Override
    public final void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((lcd) obj).F0(1);
                return;
            default:
                ((dh0) obj).a(new ru2(16, null, null));
                return;
        }
    }

    public kcd(ocd ocdVar, xcd xcdVar, dh0 dh0Var) {
        super(xcdVar);
        this.c = dh0Var;
    }
}
