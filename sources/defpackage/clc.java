package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class clc extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    public static zqc i(TL_wallet.walletTransaction wallettransaction, dlc dlcVar) {
        String a;
        zqc M = zqc.M(clc.class);
        blc blcVar = new blc(wallettransaction);
        blcVar.set(wallettransaction);
        blcVar.id = wallettransaction.id;
        blcVar.random_id = wallettransaction.random_id;
        blcVar.gasless = wallettransaction.gasless;
        blcVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        blcVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        blcVar.nft = wallettransaction.nft;
        M.H = blcVar;
        M.I = dlcVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = dlcVar.a(walletTransactionPeer.address);
        }
        M.m = a;
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof blc) {
            wallettransaction3 = ((blc) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof blc) {
            wallettransaction4 = ((blc) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.A0(wallettransaction, wallettransaction2) && !c.A0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((elc) view).h((TL_wallet.walletTransaction) zqcVar.H, (dlc) zqcVar.I, z);
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        Object obj = zqcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = zqcVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new elc(i, f6cVar, context);
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        Object obj = zqcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = zqcVar2.H;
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
