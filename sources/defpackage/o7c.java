package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class o7c extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    public static hdc i(TL_wallet.walletTransaction wallettransaction, p7c p7cVar) {
        String a;
        hdc L = hdc.L(o7c.class);
        n7c n7cVar = new n7c(wallettransaction);
        n7cVar.set(wallettransaction);
        n7cVar.id = wallettransaction.id;
        n7cVar.random_id = wallettransaction.random_id;
        n7cVar.gasless = wallettransaction.gasless;
        n7cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        n7cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        n7cVar.nft = wallettransaction.nft;
        L.H = n7cVar;
        L.I = p7cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = p7cVar.a(walletTransactionPeer.address);
        }
        L.m = a;
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof n7c) {
            wallettransaction3 = ((n7c) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof n7c) {
            wallettransaction4 = ((n7c) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.z0(wallettransaction, wallettransaction2) && !c.z0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((q7c) view).h((TL_wallet.walletTransaction) hdcVar.H, (p7c) hdcVar.I, z);
    }

    @Override
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        Object obj = hdcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = hdcVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new q7c(i, atbVar, context);
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        Object obj = hdcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = hdcVar2.H;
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
