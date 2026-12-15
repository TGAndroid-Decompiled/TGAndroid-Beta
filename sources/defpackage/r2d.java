package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class r2d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final db5 d;
    public final String e;
    public final qmc f;

    public r2d(WalletEngine2 walletEngine2, byte[] bArr, db5 db5Var, String str, qmc qmcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = db5Var;
        this.e = str;
        this.f = qmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.f;
        String str = this.e;
        db5 db5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, db5Var, str, qmcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, db5Var, str, qmcVar);
                return;
        }
    }
}
