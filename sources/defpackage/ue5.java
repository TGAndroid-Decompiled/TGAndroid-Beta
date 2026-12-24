package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_disableBackup;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;
public final class ue5 implements dyc {
    public final byte a;
    public final a b;

    public ue5(a aVar, byte b) {
        this.a = b;
        this.b = aVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        a aVar = this.b;
        switch (b) {
            case 0:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str2 = (String) obj2;
                c cVar = aVar.d;
                if (importedWalletProof == null) {
                    if (str2 != null) {
                        str = str2;
                    }
                    c.o("disable backup: failed to prove challenge: ".concat(str));
                    return;
                }
                TLMethod_wallet_disableBackup tLMethod_wallet_disableBackup = new TLMethod_wallet_disableBackup();
                tLMethod_wallet_disableBackup.new_public_key = aVar.c;
                TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                tLMethod_wallet_disableBackup.proof = walletownershipproof;
                walletownershipproof.signature = importedWalletProof.signature;
                walletownershipproof.timestamp = importedWalletProof.timestamp;
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod_wallet_disableBackup, new oc((byte) 0), new ue5(aVar, (byte) 1));
                return;
            default:
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                ?? r5 = (TLRPC.TL_error) obj2;
                c cVar2 = aVar.d;
                if (walletState == null) {
                    StringBuilder sb = new StringBuilder("disable backup: failed to disable backup on server: ");
                    if (r5 != 0) {
                        str = r5;
                    }
                    sb.append((Object) str);
                    c.o(sb.toString());
                    return;
                }
                cVar2.G0(walletState);
                cVar2.f0();
                cn.h3(new xs3((byte) 9), 1000L);
                return;
        }
    }
}
