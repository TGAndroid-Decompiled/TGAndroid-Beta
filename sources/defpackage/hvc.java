package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class hvc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final r65 d;
    public final String e;
    public final kfc f;

    public hvc(WalletEngine2 walletEngine2, byte[] bArr, r65 r65Var, String str, kfc kfcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = r65Var;
        this.e = str;
        this.f = kfcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kfc kfcVar = this.f;
        String str = this.e;
        r65 r65Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, r65Var, str, kfcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, r65Var, str, kfcVar);
                return;
        }
    }
}
