package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;
public final class r75 implements rjf {
    public final byte a;
    public final a b;

    public r75(a aVar, byte b) {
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
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod, new mc((byte) 0), new r75(aVar, (byte) 1));
                return;
            default:
                acd acdVar = (acd) obj;
                ?? r5 = (jxb) obj2;
                c cVar2 = aVar.d;
                if (acdVar == null) {
                    StringBuilder sb = new StringBuilder("disable backup: failed to disable backup on server: ");
                    if (r5 != 0) {
                        str = r5;
                    }
                    sb.append((Object) str);
                    c.o(sb.toString());
                    return;
                }
                cVar2.G0(acdVar);
                cVar2.f0();
                pm.i3(new hp3((byte) 8), 1000L);
                return;
        }
    }
}
