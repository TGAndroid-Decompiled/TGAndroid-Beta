package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class g8c extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    public static bec i(TL_wallet.walletTransaction wallettransaction, h8c h8cVar) {
        String a;
        bec L = bec.L(g8c.class);
        f8c f8cVar = new f8c(wallettransaction);
        f8cVar.set(wallettransaction);
        f8cVar.id = wallettransaction.id;
        f8cVar.random_id = wallettransaction.random_id;
        f8cVar.gasless = wallettransaction.gasless;
        f8cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        f8cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        f8cVar.nft = wallettransaction.nft;
        L.H = f8cVar;
        L.I = h8cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = h8cVar.a(walletTransactionPeer.address);
        }
        L.m = a;
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof f8c) {
            wallettransaction3 = ((f8c) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof f8c) {
            wallettransaction4 = ((f8c) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.z0(wallettransaction, wallettransaction2) && !c.z0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((i8c) view).h((TL_wallet.walletTransaction) becVar.H, (h8c) becVar.I, z);
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        Object obj = becVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = becVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new i8c(i, rtbVar, context);
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        Object obj = becVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = becVar2.H;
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
