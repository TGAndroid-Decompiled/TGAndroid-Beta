package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class mxe extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    public static d3f i(TL_wallet.walletTransaction wallettransaction, nxe nxeVar) {
        String a;
        d3f M = d3f.M(mxe.class);
        lxe lxeVar = new lxe(wallettransaction);
        lxeVar.set(wallettransaction);
        lxeVar.id = wallettransaction.id;
        lxeVar.random_id = wallettransaction.random_id;
        lxeVar.gasless = wallettransaction.gasless;
        lxeVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        lxeVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        lxeVar.nft = wallettransaction.nft;
        M.H = lxeVar;
        M.I = nxeVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = nxeVar.a(walletTransactionPeer.address);
        }
        M.m = a;
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof lxe) {
            wallettransaction3 = ((lxe) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof lxe) {
            wallettransaction4 = ((lxe) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.D0(wallettransaction, wallettransaction2) && !c.D0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ((oxe) view).h((TL_wallet.walletTransaction) d3fVar.H, (nxe) d3fVar.I, z);
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        Object obj = d3fVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = d3fVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new oxe(i, wieVar, context);
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        Object obj = d3fVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = d3fVar2.H;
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
