package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class a75 implements Runnable {
    public final byte a;
    public final c b;
    public final boolean[] c;
    public final rjf d;
    public final z95 e;

    public a75(c cVar, boolean[] zArr, rjf rjfVar, z95 z95Var, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = zArr;
        this.d = rjfVar;
        this.e = z95Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z95 z95Var = this.e;
        final rjf rjfVar = this.d;
        final boolean[] zArr = this.c;
        c cVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine2 = cVar.b;
                    if (walletEngine2 == null) {
                        rjfVar.a(null, "NULL_ENGINE");
                        return;
                    } else {
                        walletEngine2.previewTonConnect(z95Var, new rjf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                byte b2 = r1;
                                rjf rjfVar2 = rjfVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b2) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            rjfVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!zArr2[0]) {
                                            rjfVar2.a(wallettransaction, str);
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
                        rjfVar.a(null, "NULL_ENGINE");
                        return;
                    } else {
                        walletEngine22.previewTonConnect(z95Var, new rjf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                byte b2 = r1;
                                rjf rjfVar2 = rjfVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b2) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            rjfVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!zArr2[0]) {
                                            rjfVar2.a(wallettransaction, str);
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
