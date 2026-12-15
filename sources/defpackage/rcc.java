package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class rcc extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    public static iic i(TL_wallet.walletTransaction wallettransaction, scc sccVar) {
        String a;
        iic M = iic.M(rcc.class);
        qcc qccVar = new qcc(wallettransaction);
        qccVar.set(wallettransaction);
        qccVar.id = wallettransaction.id;
        qccVar.random_id = wallettransaction.random_id;
        qccVar.gasless = wallettransaction.gasless;
        qccVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        qccVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        qccVar.nft = wallettransaction.nft;
        M.H = qccVar;
        M.I = sccVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = sccVar.a(walletTransactionPeer.address);
        }
        M.m = a;
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof qcc) {
            wallettransaction3 = ((qcc) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof qcc) {
            wallettransaction4 = ((qcc) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.A0(wallettransaction, wallettransaction2) && !c.A0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((tcc) view).h((TL_wallet.walletTransaction) iicVar.H, (scc) iicVar.I, z);
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        Object obj = iicVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = iicVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new tcc(i, aybVar, context);
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        Object obj = iicVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = iicVar2.H;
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
