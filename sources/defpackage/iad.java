package defpackage;
public final class iad extends wad {
    public final byte b = 0;
    public final Object c;

    public iad(jad jadVar, jad jadVar2) {
        super(jadVar2);
        this.c = jadVar;
    }

    @Override
    public final void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((jad) obj).F0(1);
                return;
            default:
                ((fg0) obj).a(new gt2(16, null, null));
                return;
        }
    }

    public iad(mad madVar, vad vadVar, fg0 fg0Var) {
        super(vadVar);
        this.c = fg0Var;
    }
}
