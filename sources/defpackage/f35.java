package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class f35 implements Runnable {
    public final byte a;
    public final c b;
    public final boolean[] c;
    public final zec d;
    public final w55 e;

    public f35(c cVar, boolean[] zArr, zec zecVar, w55 w55Var, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = zArr;
        this.d = zecVar;
        this.e = w55Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w55 w55Var = this.e;
        final zec zecVar = this.d;
        final boolean[] zArr = this.c;
        c cVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine2 = cVar.b;
                    if (walletEngine2 == null) {
                        zecVar.a(null, "NULL_ENGINE");
                        return;
                    } else {
                        walletEngine2.previewTonConnect(w55Var, new zec() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                byte b2 = r1;
                                zec zecVar2 = zecVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b2) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            zecVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!zArr2[0]) {
                                            zecVar2.a(wallettransaction, str);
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
                        zecVar.a(null, "NULL_ENGINE");
                        return;
                    } else {
                        walletEngine22.previewTonConnect(w55Var, new zec() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                byte b2 = r1;
                                zec zecVar2 = zecVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b2) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            zecVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!zArr2[0]) {
                                            zecVar2.a(wallettransaction, str);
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
