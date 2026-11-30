package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class a10 implements gfc {
    public final byte a;
    public final i20 b;

    public a10(i20 i20Var, byte b) {
        this.a = b;
        this.b = i20Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        i20 i20Var = this.b;
        switch (b) {
            case 0:
                y57 y57Var = (y57) obj;
                if (y57Var != null && i20Var.p2 != null && (F0 = y57Var.F0()) != null) {
                    if (F0.id != 0) {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        xd7 xd7Var = i20Var.p2;
                        if (xd7Var != null) {
                            xd7Var.c.add(0, xd7Var.d(F0));
                            xd7Var.e();
                        }
                        i20Var.q2.clear();
                        i20Var.q2.addAll(i20Var.p2.c);
                        i20Var.t1.f();
                        ConnectionsManager.getInstance(i20Var.a).sendRequest(tL_account_saveMusic, null);
                        return;
                    }
                    hd hdVar = new hd(3, null, i20Var.getContext());
                    hdVar.q(180L);
                    File file = new File(y57Var.k.attachPath);
                    if (file.exists()) {
                        tc4.H(i20Var.a).g0(new ft(i20Var, hdVar, F0, (byte) 4), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                kqb kqbVar = i20Var.J0;
                new e31((FrameLayout) i20Var.b, kqbVar).o(d31.G, kqbVar).j();
                return;
        }
    }
}
