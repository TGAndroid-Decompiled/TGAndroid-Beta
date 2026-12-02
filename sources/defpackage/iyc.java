package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class iyc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final r85 d;
    public final String e;
    public final jic f;

    public iyc(WalletEngine2 walletEngine2, byte[] bArr, r85 r85Var, String str, jic jicVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = r85Var;
        this.e = str;
        this.f = jicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jic jicVar = this.f;
        String str = this.e;
        r85 r85Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, r85Var, str, jicVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, r85Var, str, jicVar);
                return;
        }
    }
}
