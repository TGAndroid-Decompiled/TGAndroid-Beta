package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class l10 implements shc {
    public final byte a;
    public final s20 b;

    public l10(s20 s20Var, byte b) {
        this.a = b;
        this.b = s20Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                a87 a87Var = (a87) obj;
                if (a87Var != null && s20Var.l2 != null && (F0 = a87Var.F0()) != null) {
                    if (F0.id != 0) {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        ag7 ag7Var = s20Var.l2;
                        if (ag7Var != null) {
                            ag7Var.c.add(0, ag7Var.d(F0));
                            ag7Var.e();
                        }
                        s20Var.m2.clear();
                        s20Var.m2.addAll(s20Var.l2.c);
                        s20Var.p1.f();
                        ConnectionsManager.getInstance(s20Var.a).sendRequest(tL_account_saveMusic, null);
                        return;
                    }
                    hd hdVar = new hd(3, null, s20Var.getContext());
                    hdVar.q(180L);
                    File file = new File(a87Var.k.attachPath);
                    if (file.exists()) {
                        vd4.H(s20Var.a).h0(new et(s20Var, hdVar, F0, (byte) 4), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                ysb ysbVar = s20Var.H0;
                new p31((FrameLayout) s20Var.b, ysbVar).o(o31.G, ysbVar).j();
                return;
        }
    }
}
