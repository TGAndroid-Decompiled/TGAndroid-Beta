package defpackage;
public final class jc1 implements phc {
    public final byte a;
    public final hgb b;

    public jc1(hgb hgbVar, byte b) {
        this.a = b;
        this.b = hgbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hgb hgbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                hgbVar.setPeriod(num.intValue());
                phc phcVar = hgbVar.B1;
                if (phcVar != null) {
                    phcVar.a(num);
                    return;
                }
                return;
            default:
                phc phcVar2 = hgbVar.C1;
                if (phcVar2 != null) {
                    phcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
