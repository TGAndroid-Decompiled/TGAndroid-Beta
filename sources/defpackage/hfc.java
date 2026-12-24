package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class hfc extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    public static ykc i(TL_wallet.walletTransaction wallettransaction, ifc ifcVar) {
        String a;
        ykc M = ykc.M(hfc.class);
        gfc gfcVar = new gfc(wallettransaction);
        gfcVar.set(wallettransaction);
        gfcVar.id = wallettransaction.id;
        gfcVar.random_id = wallettransaction.random_id;
        gfcVar.gasless = wallettransaction.gasless;
        gfcVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        gfcVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        gfcVar.nft = wallettransaction.nft;
        M.H = gfcVar;
        M.I = ifcVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = ifcVar.a(walletTransactionPeer.address);
        }
        M.m = a;
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof gfc) {
            wallettransaction3 = ((gfc) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof gfc) {
            wallettransaction4 = ((gfc) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.D0(wallettransaction, wallettransaction2) && !c.D0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((jfc) view).h((TL_wallet.walletTransaction) ykcVar.H, (ifc) ykcVar.I, z);
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        Object obj = ykcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = ykcVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new jfc(i, k0cVar, context);
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        Object obj = ykcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = ykcVar2.H;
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
