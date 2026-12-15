package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class pcc extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    public static gic i(TL_wallet.walletTransaction wallettransaction, qcc qccVar) {
        String a;
        gic M = gic.M(pcc.class);
        occ occVar = new occ(wallettransaction);
        occVar.set(wallettransaction);
        occVar.id = wallettransaction.id;
        occVar.random_id = wallettransaction.random_id;
        occVar.gasless = wallettransaction.gasless;
        occVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        occVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        occVar.nft = wallettransaction.nft;
        M.H = occVar;
        M.I = qccVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = qccVar.a(walletTransactionPeer.address);
        }
        M.m = a;
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof occ) {
            wallettransaction3 = ((occ) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof occ) {
            wallettransaction4 = ((occ) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.A0(wallettransaction, wallettransaction2) && !c.A0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ((rcc) view).h((TL_wallet.walletTransaction) gicVar.H, (qcc) gicVar.I, z);
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        Object obj = gicVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = gicVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new rcc(i, yxbVar, context);
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        Object obj = gicVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = gicVar2.H;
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
