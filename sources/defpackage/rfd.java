package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class rfd implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final eh5 d;
    public final String e;
    public final dyc f;

    public rfd(WalletEngine2 walletEngine2, byte[] bArr, eh5 eh5Var, String str, dyc dycVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = eh5Var;
        this.e = str;
        this.f = dycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dyc dycVar = this.f;
        String str = this.e;
        eh5 eh5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, eh5Var, str, dycVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, eh5Var, str, dycVar);
                return;
        }
    }
}
