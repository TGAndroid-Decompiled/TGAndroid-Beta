package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class s20 implements yvc {
    public final byte a;
    public final z30 b;

    public s20(z30 z30Var, byte b) {
        this.a = b;
        this.b = z30Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                ug7 ug7Var = (ug7) obj;
                if (ug7Var != null && z30Var.o2 != null && (F0 = ug7Var.F0()) != null) {
                    if (F0.id != 0) {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        zo7 zo7Var = z30Var.o2;
                        if (zo7Var != null) {
                            zo7Var.c.add(0, zo7Var.d(F0));
                            zo7Var.e();
                        }
                        z30Var.p2.clear();
                        z30Var.p2.addAll(z30Var.o2.c);
                        z30Var.s1.f();
                        ConnectionsManager.getInstance(z30Var.a).sendRequest(tL_account_saveMusic, null);
                        return;
                    }
                    ee eeVar = new ee(3, null, z30Var.getContext());
                    eeVar.r(180L);
                    File file = new File(ug7Var.k.attachPath);
                    if (file.exists()) {
                        kj4.H(z30Var.a).h0(new sd(z30Var, eeVar, F0, (byte) 5), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                f6c f6cVar = z30Var.K0;
                new d51((FrameLayout) z30Var.b, f6cVar).o(c51.J, f6cVar).j();
                return;
        }
    }
}
