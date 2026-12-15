package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class icc extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    public static zhc i(TL_wallet.walletTransaction wallettransaction, jcc jccVar) {
        String a;
        zhc M = zhc.M(icc.class);
        hcc hccVar = new hcc(wallettransaction);
        hccVar.set(wallettransaction);
        hccVar.id = wallettransaction.id;
        hccVar.random_id = wallettransaction.random_id;
        hccVar.gasless = wallettransaction.gasless;
        hccVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        hccVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        hccVar.nft = wallettransaction.nft;
        M.H = hccVar;
        M.I = jccVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = jccVar.a(walletTransactionPeer.address);
        }
        M.m = a;
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof hcc) {
            wallettransaction3 = ((hcc) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof hcc) {
            wallettransaction4 = ((hcc) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.A0(wallettransaction, wallettransaction2) && !c.A0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((kcc) view).h((TL_wallet.walletTransaction) zhcVar.H, (jcc) zhcVar.I, z);
    }

    @Override
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        Object obj = zhcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = zhcVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new kcc(i, rxbVar, context);
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        Object obj = zhcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = zhcVar2.H;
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
