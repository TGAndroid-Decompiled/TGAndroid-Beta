package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class j7c extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    public static cdc i(TL_wallet.walletTransaction wallettransaction, k7c k7cVar) {
        String a;
        cdc K = cdc.K(j7c.class);
        i7c i7cVar = new i7c(wallettransaction);
        i7cVar.set(wallettransaction);
        i7cVar.id = wallettransaction.id;
        i7cVar.random_id = wallettransaction.random_id;
        i7cVar.gasless = wallettransaction.gasless;
        i7cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        i7cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        i7cVar.nft = wallettransaction.nft;
        K.H = i7cVar;
        K.I = k7cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = k7cVar.a(walletTransactionPeer.address);
        }
        K.m = a;
        return K;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof i7c) {
            wallettransaction3 = ((i7c) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof i7c) {
            wallettransaction4 = ((i7c) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.z0(wallettransaction, wallettransaction2) && !c.z0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        ((l7c) view).h((TL_wallet.walletTransaction) cdcVar.H, (k7c) cdcVar.I, z);
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        Object obj = cdcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = cdcVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new l7c(i, vsbVar, context);
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        Object obj = cdcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = cdcVar2.H;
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
