package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class a5c extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    public static tac i(TL_wallet.walletTransaction wallettransaction, b5c b5cVar) {
        String a;
        tac K = tac.K(a5c.class);
        z4c z4cVar = new z4c(wallettransaction);
        z4cVar.set(wallettransaction);
        z4cVar.id = wallettransaction.id;
        z4cVar.random_id = wallettransaction.random_id;
        z4cVar.gasless = wallettransaction.gasless;
        z4cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        z4cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        z4cVar.nft = wallettransaction.nft;
        K.H = z4cVar;
        K.I = b5cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = b5cVar.a(walletTransactionPeer.address);
        }
        K.m = a;
        return K;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof z4c) {
            wallettransaction3 = ((z4c) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof z4c) {
            wallettransaction4 = ((z4c) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.w0(wallettransaction, wallettransaction2) && !c.w0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((c5c) view).h((TL_wallet.walletTransaction) tacVar.H, (b5c) tacVar.I, z);
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        Object obj = tacVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = tacVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new c5c(i, kqbVar, context);
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        Object obj = tacVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = tacVar2.H;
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
