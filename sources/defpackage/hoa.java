package defpackage;
public final class hoa implements d8f {
    public final byte a;
    public final uqa b;

    public hoa(uqa uqaVar, byte b) {
        this.a = b;
        this.b = uqaVar;
    }

    @Override
    public final void a(Object obj) {
        mda mdaVar;
        byte b = this.a;
        uqa uqaVar = this.b;
        xdb xdbVar = (xdb) obj;
        switch (b) {
            case 0:
                uqaVar.getClass();
                mdaVar = new mda(uqaVar, xdbVar, (byte) 12);
                break;
            default:
                int[] iArr = uqa.i2;
                mdaVar = new mda(uqaVar, xdbVar, (byte) 12);
                break;
        }
        nm.i3(mdaVar, 100L);
    }
}
