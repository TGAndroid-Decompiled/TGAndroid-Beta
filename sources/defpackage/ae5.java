package defpackage;
public final class ae5 implements vwc {
    public final byte a;
    public final vwc b;

    public ae5(vwc vwcVar, byte b) {
        this.a = b;
        this.b = vwcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                vwcVar.a((ue5) obj, (String) obj2);
                return;
            default:
                vwcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
