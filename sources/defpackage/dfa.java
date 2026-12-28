package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dfa implements Runnable {
    public final byte a;
    public final vfa b;
    public final TLRPC.TL_error c;
    public final e d;
    public final cxd e;

    public dfa(vfa vfaVar, TLRPC.TL_error tL_error, e eVar, cxd cxdVar, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = tL_error;
        this.d = eVar;
        this.e = cxdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cxd cxdVar = this.e;
        e eVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                qk.c0(vfaVar.currentAccount, tL_error, eVar, cxdVar, new Object[0]);
                return;
            default:
                qk.c0(vfaVar.currentAccount, tL_error, eVar, cxdVar, new Object[0]);
                return;
        }
    }
}
