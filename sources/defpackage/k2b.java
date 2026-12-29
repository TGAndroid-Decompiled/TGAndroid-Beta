package defpackage;
public final class k2b implements Runnable {
    public final byte a;
    public final p b;
    public final s61[] c;
    public final ejd d;
    public final String e;

    public k2b(p pVar, s61[] s61VarArr, ejd ejdVar, String str, byte b) {
        this.a = b;
        this.b = pVar;
        this.c = s61VarArr;
        this.d = ejdVar;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        ejd ejdVar = this.d;
        s61[] s61VarArr = this.c;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.a(s61VarArr[0], fj6.a0(null, null, 2131749239, ck0.h().e(ejdVar.floor_price, ejdVar.currency), str));
                return;
            default:
                pVar.a(s61VarArr[0], fj6.a0(null, null, 2131749247, ck0.h().e(ejdVar.average_price, ejdVar.currency), str));
                return;
        }
    }
}
