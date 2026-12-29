package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class c30 implements ubf {
    public final byte a;
    public final j40 b;

    public c30(j40 j40Var, byte b) {
        this.a = b;
        this.b = j40Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Document I0;
        byte b = this.a;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                dc7 dc7Var = (dc7) obj;
                if (dc7Var != null && j40Var.o2 != null && (I0 = dc7Var.I0()) != null) {
                    if (I0.id != 0) {
                        ?? tLMethod = new TLMethod();
                        z5c z5cVar = new z5c((byte) 0);
                        tLMethod.id = z5cVar;
                        z5cVar.id = I0.id;
                        z5cVar.access_hash = I0.access_hash;
                        z5cVar.file_reference = I0.file_reference;
                        hk7 hk7Var = j40Var.o2;
                        if (hk7Var != null) {
                            hk7Var.c.add(0, hk7Var.d(I0));
                            hk7Var.e();
                        }
                        j40Var.p2.clear();
                        j40Var.p2.addAll(j40Var.o2.c);
                        j40Var.s1.f();
                        ConnectionsManager.getInstance(j40Var.a).sendRequest(tLMethod, null);
                        return;
                    }
                    ze zeVar = new ze(3, null, j40Var.getContext());
                    zeVar.r(180L);
                    File file = new File(dc7Var.k.attachPath);
                    if (file.exists()) {
                        pg4.I(j40Var.a).i0(new xi7(j40Var, zeVar, I0, (byte) 6), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                ule uleVar = j40Var.K0;
                new v41((FrameLayout) j40Var.b, uleVar).o(u41.J, uleVar).j();
                return;
        }
    }
}
