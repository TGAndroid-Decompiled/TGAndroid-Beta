package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ch9 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final kyc c;
    public final e d;

    public ch9(String str, kyc kycVar, e eVar) {
        this.b = str;
        this.c = kycVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        kyc kycVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                eh9.p(eVar, 0, new ch9(str, kycVar, eVar));
                return;
            default:
                if (str != null) {
                    kycVar.a(str);
                    return;
                } else {
                    d61.b0(eVar).N(xo6.M0(2131745420, null), xo6.M0(2131751028, null)).j();
                    return;
                }
        }
    }

    public ch9(e eVar, String str, kyc kycVar) {
        this.d = eVar;
        this.b = str;
        this.c = kycVar;
    }
}
