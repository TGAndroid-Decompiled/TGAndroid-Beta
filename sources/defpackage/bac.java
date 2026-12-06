package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class bac extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    public static yfc i(TL_wallet.walletTransaction wallettransaction, cac cacVar) {
        String a;
        yfc L = yfc.L(bac.class);
        aac aacVar = new aac(wallettransaction);
        aacVar.set(wallettransaction);
        aacVar.id = wallettransaction.id;
        aacVar.random_id = wallettransaction.random_id;
        aacVar.gasless = wallettransaction.gasless;
        aacVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        aacVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        aacVar.nft = wallettransaction.nft;
        L.H = aacVar;
        L.I = cacVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = cacVar.a(walletTransactionPeer.address);
        }
        L.m = a;
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof aac) {
            wallettransaction3 = ((aac) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof aac) {
            wallettransaction4 = ((aac) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.z0(wallettransaction, wallettransaction2) && !c.z0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((dac) view).h((TL_wallet.walletTransaction) yfcVar.H, (cac) yfcVar.I, z);
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        Object obj = yfcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = yfcVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new dac(i, nvbVar, context);
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        Object obj = yfcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = yfcVar2.H;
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
