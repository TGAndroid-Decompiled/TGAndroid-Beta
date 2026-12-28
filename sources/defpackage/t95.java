package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class t95 implements Runnable {
    public final byte a;
    public final c b;
    public final boolean[] c;
    public final w7f d;
    public final rc5 e;

    public t95(c cVar, boolean[] zArr, w7f w7fVar, rc5 rc5Var, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = zArr;
        this.d = w7fVar;
        this.e = rc5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rc5 rc5Var = this.e;
        final w7f w7fVar = this.d;
        final boolean[] zArr = this.c;
        c cVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine2 = cVar.b;
                    if (walletEngine2 == null) {
                        w7fVar.a(null, "NULL_ENGINE");
                        return;
                    } else {
                        walletEngine2.previewTonConnect(rc5Var, new w7f() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                byte b2 = r1;
                                w7f w7fVar2 = w7fVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b2) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            w7fVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!zArr2[0]) {
                                            w7fVar2.a(wallettransaction, str);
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
                        w7fVar.a(null, "NULL_ENGINE");
                        return;
                    } else {
                        walletEngine22.previewTonConnect(rc5Var, new w7f() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                byte b2 = r1;
                                w7f w7fVar2 = w7fVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b2) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            w7fVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!zArr2[0]) {
                                            w7fVar2.a(wallettransaction, str);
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
