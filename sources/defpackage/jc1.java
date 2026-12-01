package defpackage;
public final class jc1 implements vhc {
    public final byte a;
    public final lgb b;

    public jc1(lgb lgbVar, byte b) {
        this.a = b;
        this.b = lgbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        lgb lgbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                lgbVar.setPeriod(num.intValue());
                vhc vhcVar = lgbVar.B1;
                if (vhcVar != null) {
                    vhcVar.a(num);
                    return;
                }
                return;
            default:
                vhc vhcVar2 = lgbVar.C1;
                if (vhcVar2 != null) {
                    vhcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
