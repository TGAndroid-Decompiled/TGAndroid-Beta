package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class pac extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    public static ggc i(TL_wallet.walletTransaction wallettransaction, qac qacVar) {
        String a;
        ggc L = ggc.L(pac.class);
        oac oacVar = new oac(wallettransaction);
        oacVar.set(wallettransaction);
        oacVar.id = wallettransaction.id;
        oacVar.random_id = wallettransaction.random_id;
        oacVar.gasless = wallettransaction.gasless;
        oacVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        oacVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        oacVar.nft = wallettransaction.nft;
        L.H = oacVar;
        L.I = qacVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = qacVar.a(walletTransactionPeer.address);
        }
        L.m = a;
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof oac) {
            wallettransaction3 = ((oac) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof oac) {
            wallettransaction4 = ((oac) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.z0(wallettransaction, wallettransaction2) && !c.z0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((rac) view).h((TL_wallet.walletTransaction) ggcVar.H, (qac) ggcVar.I, z);
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        Object obj = ggcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = ggcVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new rac(i, ewbVar, context);
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        Object obj = ggcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = ggcVar2.H;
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
