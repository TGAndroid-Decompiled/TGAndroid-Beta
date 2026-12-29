package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class p0f extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    public static v6f i(TL_wallet.walletTransaction wallettransaction, q0f q0fVar) {
        String a;
        v6f M = v6f.M(p0f.class);
        o0f o0fVar = new o0f(wallettransaction);
        o0fVar.set(wallettransaction);
        o0fVar.id = wallettransaction.id;
        o0fVar.random_id = wallettransaction.random_id;
        o0fVar.gasless = wallettransaction.gasless;
        o0fVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        o0fVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        o0fVar.nft = wallettransaction.nft;
        M.H = o0fVar;
        M.I = q0fVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = q0fVar.a(walletTransactionPeer.address);
        }
        M.m = a;
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof o0f) {
            wallettransaction3 = ((o0f) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof o0f) {
            wallettransaction4 = ((o0f) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.D0(wallettransaction, wallettransaction2) && !c.D0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((r0f) view).h((TL_wallet.walletTransaction) v6fVar.H, (q0f) v6fVar.I, z);
    }

    @Override
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        Object obj = v6fVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = v6fVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new r0f(i, uleVar, context);
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        Object obj = v6fVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = v6fVar2.H;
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
