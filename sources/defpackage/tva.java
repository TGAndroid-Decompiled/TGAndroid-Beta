package defpackage;
public final class tva implements Runnable {
    public final byte a;
    public final p b;
    public final g61[] c;
    public final yrd d;
    public final String e;

    public tva(p pVar, g61[] g61VarArr, yrd yrdVar, String str, byte b) {
        this.a = b;
        this.b = pVar;
        this.c = g61VarArr;
        this.d = yrdVar;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        yrd yrdVar = this.d;
        g61[] g61VarArr = this.c;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.a(g61VarArr[0], rf6.a0(null, null, 2131749239, wj0.h().e(yrdVar.floor_price, yrdVar.currency), str));
                return;
            default:
                pVar.a(g61VarArr[0], rf6.a0(null, null, 2131749247, wj0.h().e(yrdVar.average_price, yrdVar.currency), str));
                return;
        }
    }
}
