package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class n75 implements Runnable {
    public volatile boolean a;
    public Runnable b;
    public final String c;
    public final wud d;
    public final String e;
    public final rjf f;
    public final c h;

    public n75(c cVar, String str, wud wudVar, String str2, rjf rjfVar) {
        this.h = cVar;
        this.c = str;
        this.d = wudVar;
        this.e = str2;
        this.f = rjfVar;
    }

    @Override
    public final synchronized void run() {
        try {
            try {
                if (this.a) {
                    return;
                }
                WalletEngine2 walletEngine2 = this.h.b;
                String str = this.c;
                wud wudVar = this.d;
                String str2 = wudVar.address;
                String str3 = this.e;
                this.b = walletEngine2.emulateSendNFT(str, str2, str3, new tv0(this, wudVar, str3, this.f, (byte) 6));
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
