package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class r30 implements qhe {
    public final byte a;
    public final y40 b;

    public r30(y40 y40Var, byte b) {
        this.a = b;
        this.b = y40Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Document I0;
        byte b = this.a;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                vh7 vh7Var = (vh7) obj;
                if (vh7Var != null && y40Var.o2 != null && (I0 = vh7Var.I0()) != null) {
                    if (I0.id != 0) {
                        ?? tLMethod = new TLMethod();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tLMethod.id = tL_inputDocument;
                        tL_inputDocument.id = I0.id;
                        tL_inputDocument.access_hash = I0.access_hash;
                        tL_inputDocument.file_reference = I0.file_reference;
                        fq7 fq7Var = y40Var.o2;
                        if (fq7Var != null) {
                            fq7Var.c.add(0, fq7Var.d(I0));
                            fq7Var.e();
                        }
                        y40Var.p2.clear();
                        y40Var.p2.addAll(y40Var.o2.c);
                        y40Var.s1.f();
                        ConnectionsManager.getInstance(y40Var.a).sendRequest(tLMethod, null);
                        return;
                    }
                    df dfVar = new df(3, null, y40Var.getContext());
                    dfVar.r(180L);
                    File file = new File(vh7Var.k.attachPath);
                    if (file.exists()) {
                        hk4.I(y40Var.a).i0(new vo7(y40Var, dfVar, I0, (byte) 6), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                krd krdVar = y40Var.K0;
                new x51((FrameLayout) y40Var.b, krdVar).o(w51.J, krdVar).j();
                return;
        }
    }
}
