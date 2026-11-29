package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class k5c extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    public static ebc i(TL_wallet.walletTransaction wallettransaction, l5c l5cVar) {
        String a;
        ebc K = ebc.K(k5c.class);
        j5c j5cVar = new j5c(wallettransaction);
        j5cVar.set(wallettransaction);
        j5cVar.id = wallettransaction.id;
        j5cVar.random_id = wallettransaction.random_id;
        j5cVar.gasless = wallettransaction.gasless;
        j5cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        j5cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        j5cVar.nft = wallettransaction.nft;
        K.H = j5cVar;
        K.I = l5cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = l5cVar.a(walletTransactionPeer.address);
        }
        K.m = a;
        return K;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof j5c) {
            wallettransaction3 = ((j5c) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof j5c) {
            wallettransaction4 = ((j5c) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.w0(wallettransaction, wallettransaction2) && !c.w0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((m5c) view).h((TL_wallet.walletTransaction) ebcVar.H, (l5c) ebcVar.I, z);
    }

    @Override
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        Object obj = ebcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = ebcVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new m5c(i, wqbVar, context);
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        Object obj = ebcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = ebcVar2.H;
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
