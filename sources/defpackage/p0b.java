package defpackage;
public final class p0b implements Runnable {
    public final byte a;
    public final p b;
    public final r61[] c;
    public final kgd d;
    public final String e;

    public p0b(p pVar, r61[] r61VarArr, kgd kgdVar, String str, byte b) {
        this.a = b;
        this.b = pVar;
        this.c = r61VarArr;
        this.d = kgdVar;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        kgd kgdVar = this.d;
        r61[] r61VarArr = this.c;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.a(r61VarArr[0], ki6.a0(null, null, 2131749239, ck0.h().e(kgdVar.floor_price, kgdVar.currency), str));
                return;
            default:
                pVar.a(r61VarArr[0], ki6.a0(null, null, 2131749247, ck0.h().e(kgdVar.average_price, kgdVar.currency), str));
                return;
        }
    }
}
