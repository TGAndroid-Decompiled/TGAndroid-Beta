package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class j20 implements glc {
    public final byte a;
    public final q30 b;

    public j20(q30 q30Var, byte b) {
        this.a = b;
        this.b = q30Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        q30 q30Var = this.b;
        switch (b) {
            case 0:
                pa7 pa7Var = (pa7) obj;
                if (pa7Var != null && q30Var.l2 != null && (F0 = pa7Var.F0()) != null) {
                    if (F0.id != 0) {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        si7 si7Var = q30Var.l2;
                        if (si7Var != null) {
                            si7Var.c.add(0, si7Var.d(F0));
                            si7Var.e();
                        }
                        q30Var.m2.clear();
                        q30Var.m2.addAll(q30Var.l2.c);
                        q30Var.p1.f();
                        ConnectionsManager.getInstance(q30Var.a).sendRequest(tL_account_saveMusic, null);
                        return;
                    }
                    de deVar = new de(3, null, q30Var.getContext());
                    deVar.r(180L);
                    File file = new File(pa7Var.k.attachPath);
                    if (file.exists()) {
                        hf4.H(q30Var.a).h0(new rd(q30Var, deVar, F0, (byte) 5), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                iwb iwbVar = q30Var.H0;
                new m41((FrameLayout) q30Var.b, iwbVar).o(l41.G, iwbVar).j();
                return;
        }
    }
}
