package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class a20 implements rfc {
    public final byte a;
    public final i30 b;

    public a20(i30 i30Var, byte b) {
        this.a = b;
        this.b = i30Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        i30 i30Var = this.b;
        switch (b) {
            case 0:
                s67 s67Var = (s67) obj;
                if (s67Var != null && i30Var.p2 != null && (F0 = s67Var.F0()) != null) {
                    if (F0.id != 0) {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        te7 te7Var = i30Var.p2;
                        if (te7Var != null) {
                            te7Var.c.add(0, te7Var.d(F0));
                            te7Var.e();
                        }
                        i30Var.q2.clear();
                        i30Var.q2.addAll(i30Var.p2.c);
                        i30Var.t1.f();
                        ConnectionsManager.getInstance(i30Var.a).sendRequest(tL_account_saveMusic, null);
                        return;
                    }
                    ie ieVar = new ie(3, null, i30Var.getContext());
                    ieVar.q(180L);
                    File file = new File(s67Var.k.attachPath);
                    if (file.exists()) {
                        ad4.G(i30Var.a).f0(new gu(i30Var, ieVar, F0, (byte) 4), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                wqb wqbVar = i30Var.J0;
                new d41((FrameLayout) i30Var.b, wqbVar).o(c41.G, wqbVar).j();
                return;
        }
    }
}
