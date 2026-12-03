package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class hyc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final q85 d;
    public final String e;
    public final iic f;

    public hyc(WalletEngine2 walletEngine2, byte[] bArr, q85 q85Var, String str, iic iicVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = q85Var;
        this.e = str;
        this.f = iicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iic iicVar = this.f;
        String str = this.e;
        q85 q85Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, q85Var, str, iicVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, q85Var, str, iicVar);
                return;
        }
    }
}
