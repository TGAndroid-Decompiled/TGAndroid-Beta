package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class tcc extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    public static kic i(TL_wallet.walletTransaction wallettransaction, ucc uccVar) {
        String a;
        kic M = kic.M(tcc.class);
        scc sccVar = new scc(wallettransaction);
        sccVar.set(wallettransaction);
        sccVar.id = wallettransaction.id;
        sccVar.random_id = wallettransaction.random_id;
        sccVar.gasless = wallettransaction.gasless;
        sccVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        sccVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        sccVar.nft = wallettransaction.nft;
        M.H = sccVar;
        M.I = uccVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = uccVar.a(walletTransactionPeer.address);
        }
        M.m = a;
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof scc) {
            wallettransaction3 = ((scc) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof scc) {
            wallettransaction4 = ((scc) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.A0(wallettransaction, wallettransaction2) && !c.A0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((vcc) view).h((TL_wallet.walletTransaction) kicVar.H, (ucc) kicVar.I, z);
    }

    @Override
    public final boolean c(kic kicVar, kic kicVar2) {
        Object obj = kicVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = kicVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new vcc(i, cybVar, context);
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        Object obj = kicVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = kicVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}
