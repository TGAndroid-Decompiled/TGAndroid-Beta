package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class h8c extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    public static cec i(TL_wallet.walletTransaction wallettransaction, i8c i8cVar) {
        String a;
        cec L = cec.L(h8c.class);
        g8c g8cVar = new g8c(wallettransaction);
        g8cVar.set(wallettransaction);
        g8cVar.id = wallettransaction.id;
        g8cVar.random_id = wallettransaction.random_id;
        g8cVar.gasless = wallettransaction.gasless;
        g8cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        g8cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        g8cVar.nft = wallettransaction.nft;
        L.H = g8cVar;
        L.I = i8cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = i8cVar.a(walletTransactionPeer.address);
        }
        L.m = a;
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof g8c) {
            wallettransaction3 = ((g8c) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof g8c) {
            wallettransaction4 = ((g8c) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.z0(wallettransaction, wallettransaction2) && !c.z0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((j8c) view).h((TL_wallet.walletTransaction) cecVar.H, (i8c) cecVar.I, z);
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        Object obj = cecVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = cecVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new j8c(i, stbVar, context);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        Object obj = cecVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = cecVar2.H;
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
