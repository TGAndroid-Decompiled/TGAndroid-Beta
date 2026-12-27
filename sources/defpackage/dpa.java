package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dpa implements Runnable {
    public final byte a;
    public final wpa b;
    public final TLRPC.TL_error c;
    public final e d;
    public final a5d e;

    public dpa(wpa wpaVar, TLRPC.TL_error tL_error, e eVar, a5d a5dVar, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = tL_error;
        this.d = eVar;
        this.e = a5dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a5d a5dVar = this.e;
        e eVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                dl.c0(wpaVar.currentAccount, tL_error, eVar, a5dVar, new Object[0]);
                return;
            default:
                dl.c0(wpaVar.currentAccount, tL_error, eVar, a5dVar, new Object[0]);
                return;
        }
    }
}
