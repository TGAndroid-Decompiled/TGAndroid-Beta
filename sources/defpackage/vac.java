package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class vac extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    public static sgc i(TL_wallet.walletTransaction wallettransaction, wac wacVar) {
        String a;
        sgc L = sgc.L(vac.class);
        uac uacVar = new uac(wallettransaction);
        uacVar.set(wallettransaction);
        uacVar.id = wallettransaction.id;
        uacVar.random_id = wallettransaction.random_id;
        uacVar.gasless = wallettransaction.gasless;
        uacVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        uacVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        uacVar.nft = wallettransaction.nft;
        L.H = uacVar;
        L.I = wacVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = wacVar.a(walletTransactionPeer.address);
        }
        L.m = a;
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof uac) {
            wallettransaction3 = ((uac) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof uac) {
            wallettransaction4 = ((uac) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.z0(wallettransaction, wallettransaction2) && !c.z0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((xac) view).h((TL_wallet.walletTransaction) sgcVar.H, (wac) sgcVar.I, z);
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        Object obj = sgcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = sgcVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new xac(i, iwbVar, context);
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        Object obj = sgcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = sgcVar2.H;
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
