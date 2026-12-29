package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class u95 implements Runnable {
    public final byte a;
    public final c b;
    public final boolean[] c;
    public final nbf d;
    public final tc5 e;

    public u95(c cVar, boolean[] zArr, nbf nbfVar, tc5 tc5Var, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = zArr;
        this.d = nbfVar;
        this.e = tc5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tc5 tc5Var = this.e;
        final nbf nbfVar = this.d;
        final boolean[] zArr = this.c;
        c cVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine2 = cVar.b;
                    if (walletEngine2 == null) {
                        nbfVar.a(null, "NULL_ENGINE");
                        return;
                    } else {
                        walletEngine2.previewTonConnect(tc5Var, new nbf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                byte b2 = r1;
                                nbf nbfVar2 = nbfVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b2) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            nbfVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!zArr2[0]) {
                                            nbfVar2.a(wallettransaction, str);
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
                        nbfVar.a(null, "NULL_ENGINE");
                        return;
                    } else {
                        walletEngine22.previewTonConnect(tc5Var, new nbf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                byte b2 = r1;
                                nbf nbfVar2 = nbfVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b2) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            nbfVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!zArr2[0]) {
                                            nbfVar2.a(wallettransaction, str);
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
