package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;
public final class ka5 implements w7f {
    public final byte a;
    public final a b;

    public ka5(a aVar, byte b) {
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
                ?? tLMethod = new TLMethod();
                tLMethod.new_public_key = aVar.c;
                ?? tLObject = new TLObject();
                tLMethod.proof = tLObject;
                tLObject.signature = importedWalletProof.signature;
                tLObject.timestamp = importedWalletProof.timestamp;
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod, new lc((byte) 0), new ka5(aVar, (byte) 1));
                return;
            default:
                a2d a2dVar = (a2d) obj;
                ?? r5 = (TLRPC.TL_error) obj2;
                c cVar2 = aVar.d;
                if (a2dVar == null) {
                    StringBuilder sb = new StringBuilder("disable backup: failed to disable backup on server: ");
                    if (r5 != 0) {
                        str = r5;
                    }
                    sb.append((Object) str);
                    c.o(sb.toString());
                    return;
                }
                cVar2.G0(a2dVar);
                cVar2.f0();
                nm.i3(new wq3((byte) 8), 1000L);
                return;
        }
    }
}
