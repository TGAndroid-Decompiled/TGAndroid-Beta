package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class h6c extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    public static acc i(TL_wallet.walletTransaction wallettransaction, i6c i6cVar) {
        String a;
        acc K = acc.K(h6c.class);
        g6c g6cVar = new g6c(wallettransaction);
        g6cVar.set(wallettransaction);
        g6cVar.id = wallettransaction.id;
        g6cVar.random_id = wallettransaction.random_id;
        g6cVar.gasless = wallettransaction.gasless;
        g6cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        g6cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        g6cVar.nft = wallettransaction.nft;
        K.H = g6cVar;
        K.I = i6cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = i6cVar.a(walletTransactionPeer.address);
        }
        K.m = a;
        return K;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof g6c) {
            wallettransaction3 = ((g6c) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof g6c) {
            wallettransaction4 = ((g6c) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.z0(wallettransaction, wallettransaction2) && !c.z0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((j6c) view).h((TL_wallet.walletTransaction) accVar.H, (i6c) accVar.I, z);
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        Object obj = accVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = accVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new j6c(i, trbVar, context);
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        Object obj = accVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = accVar2.H;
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
