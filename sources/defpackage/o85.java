package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class o85 implements Runnable {
    public final byte a;
    public final c b;
    public final boolean[] c;
    public final vpc d;
    public final ob5 e;

    public o85(c cVar, boolean[] zArr, vpc vpcVar, ob5 ob5Var, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = zArr;
        this.d = vpcVar;
        this.e = ob5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ob5 ob5Var = this.e;
        final vpc vpcVar = this.d;
        final boolean[] zArr = this.c;
        c cVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine2 = cVar.b;
                    if (walletEngine2 == null) {
                        vpcVar.a(null, "NULL_ENGINE");
                        return;
                    } else {
                        walletEngine2.previewTonConnect(ob5Var, new vpc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                byte b2 = r1;
                                vpc vpcVar2 = vpcVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b2) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            vpcVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!zArr2[0]) {
                                            vpcVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine22 = cVar.b;
                    if (walletEngine22 == null) {
                        vpcVar.a(null, "NULL_ENGINE");
                        return;
                    } else {
                        walletEngine22.previewTonConnect(ob5Var, new vpc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                byte b2 = r1;
                                vpc vpcVar2 = vpcVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b2) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            vpcVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!zArr2[0]) {
                                            vpcVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                return;
        }
    }
}
