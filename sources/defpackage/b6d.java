package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class b6d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final ob5 d;
    public final String e;
    public final vpc f;

    public b6d(WalletEngine2 walletEngine2, byte[] bArr, ob5 ob5Var, String str, vpc vpcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = ob5Var;
        this.e = str;
        this.f = vpcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vpc vpcVar = this.f;
        String str = this.e;
        ob5 ob5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, ob5Var, str, vpcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, ob5Var, str, vpcVar);
                return;
        }
    }
}
