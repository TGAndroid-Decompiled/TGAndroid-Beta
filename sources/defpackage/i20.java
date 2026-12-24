package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_saveMusic;
public final class i20 implements cqc {
    public final byte a;
    public final p30 b;

    public i20(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Document I0;
        byte b = this.a;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                fc7 fc7Var = (fc7) obj;
                if (fc7Var != null && p30Var.l2 != null && (I0 = fc7Var.I0()) != null) {
                    if (I0.id != 0) {
                        TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tLMethod_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = I0.id;
                        tL_inputDocument.access_hash = I0.access_hash;
                        tL_inputDocument.file_reference = I0.file_reference;
                        kk7 kk7Var = p30Var.l2;
                        if (kk7Var != null) {
                            kk7Var.c.add(0, kk7Var.d(I0));
                            kk7Var.e();
                        }
                        p30Var.m2.clear();
                        p30Var.m2.addAll(p30Var.l2.c);
                        p30Var.p1.f();
                        ConnectionsManager.getInstance(p30Var.a).sendRequest(tLMethod_account_saveMusic, null);
                        return;
                    }
                    de deVar = new de(3, null, p30Var.getContext());
                    deVar.r(180L);
                    File file = new File(fc7Var.k.attachPath);
                    if (file.exists()) {
                        uf4.I(p30Var.a).i0(new rd(p30Var, deVar, I0, (byte) 5), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                k0c k0cVar = p30Var.H0;
                new j41((FrameLayout) p30Var.b, k0cVar).o(i41.G, k0cVar).j();
                return;
        }
    }
}
