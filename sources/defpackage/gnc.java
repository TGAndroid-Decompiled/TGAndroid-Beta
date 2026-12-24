package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class gnc extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    public static htc i(TL_wallet.walletTransaction wallettransaction, hnc hncVar) {
        String a;
        htc M = htc.M(gnc.class);
        fnc fncVar = new fnc(wallettransaction);
        fncVar.set(wallettransaction);
        fncVar.id = wallettransaction.id;
        fncVar.random_id = wallettransaction.random_id;
        fncVar.gasless = wallettransaction.gasless;
        fncVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        fncVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        fncVar.nft = wallettransaction.nft;
        M.H = fncVar;
        M.I = hncVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = hncVar.a(walletTransactionPeer.address);
        }
        M.m = a;
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof fnc) {
            wallettransaction3 = ((fnc) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof fnc) {
            wallettransaction4 = ((fnc) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.D0(wallettransaction, wallettransaction2) && !c.D0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((inc) view).h((TL_wallet.walletTransaction) htcVar.H, (hnc) htcVar.I, z);
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        Object obj = htcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = htcVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new inc(i, h8cVar, context);
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        Object obj = htcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = htcVar2.H;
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
