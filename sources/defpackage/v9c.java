package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class v9c extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    public static rfc i(TL_wallet.walletTransaction wallettransaction, w9c w9cVar) {
        String a;
        rfc L = rfc.L(v9c.class);
        u9c u9cVar = new u9c(wallettransaction);
        u9cVar.set(wallettransaction);
        u9cVar.id = wallettransaction.id;
        u9cVar.random_id = wallettransaction.random_id;
        u9cVar.gasless = wallettransaction.gasless;
        u9cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        u9cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        u9cVar.nft = wallettransaction.nft;
        L.H = u9cVar;
        L.I = w9cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = w9cVar.a(walletTransactionPeer.address);
        }
        L.m = a;
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof u9c) {
            wallettransaction3 = ((u9c) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof u9c) {
            wallettransaction4 = ((u9c) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.z0(wallettransaction, wallettransaction2) && !c.z0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((x9c) view).h((TL_wallet.walletTransaction) rfcVar.H, (w9c) rfcVar.I, z);
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        Object obj = rfcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = rfcVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new x9c(i, hvbVar, context);
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        Object obj = rfcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = rfcVar2.H;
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
