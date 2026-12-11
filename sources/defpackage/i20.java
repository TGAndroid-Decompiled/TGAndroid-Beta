package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class i20 implements xkc {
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
                ca7 ca7Var = (ca7) obj;
                if (ca7Var != null && p30Var.l2 != null && (F0 = ca7Var.F0()) != null) {
                    if (F0.id != 0) {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        gi7 gi7Var = p30Var.l2;
                        if (gi7Var != null) {
                            gi7Var.c.add(0, gi7Var.d(F0));
                            gi7Var.e();
                        }
                        p30Var.m2.clear();
                        p30Var.m2.addAll(p30Var.l2.c);
                        p30Var.p1.f();
                        ConnectionsManager.getInstance(p30Var.a).sendRequest(tL_account_saveMusic, null);
                        return;
                    }
                    ce ceVar = new ce(3, null, p30Var.getContext());
                    ceVar.r(180L);
                    File file = new File(ca7Var.k.attachPath);
                    if (file.exists()) {
                        gf4.H(p30Var.a).h0(new qd(p30Var, ceVar, F0, (byte) 5), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                ewb ewbVar = p30Var.H0;
                new m41((FrameLayout) p30Var.b, ewbVar).o(l41.G, ewbVar).j();
                return;
        }
    }
}
