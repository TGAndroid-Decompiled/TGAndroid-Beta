package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class i20 implements qmc {
    public final byte a;
    public final p30 b;

    public i20(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                xa7 xa7Var = (xa7) obj;
                if (xa7Var != null && p30Var.l2 != null && (F0 = xa7Var.F0()) != null) {
                    if (F0.id != 0) {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        dj7 dj7Var = p30Var.l2;
                        if (dj7Var != null) {
                            dj7Var.c.add(0, dj7Var.d(F0));
                            dj7Var.e();
                        }
                        p30Var.m2.clear();
                        p30Var.m2.addAll(p30Var.l2.c);
                        p30Var.p1.f();
                        ConnectionsManager.getInstance(p30Var.a).sendRequest(tL_account_saveMusic, null);
                        return;
                    }
                    de deVar = new de(3, null, p30Var.getContext());
                    deVar.r(180L);
                    File file = new File(xa7Var.k.attachPath);
                    if (file.exists()) {
                        uf4.H(p30Var.a).h0(new rd(p30Var, deVar, F0, (byte) 5), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                rxb rxbVar = p30Var.H0;
                new m41((FrameLayout) p30Var.b, rxbVar).o(l41.G, rxbVar).j();
                return;
        }
    }
}
