package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class c30 implements d8f {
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
                xa7 xa7Var = (xa7) obj;
                if (xa7Var != null && j40Var.o2 != null && (I0 = xa7Var.I0()) != null) {
                    if (I0.id != 0) {
                        ?? tLMethod = new TLMethod();
                        i3c i3cVar = new i3c((byte) 0);
                        tLMethod.id = i3cVar;
                        i3cVar.id = I0.id;
                        i3cVar.access_hash = I0.access_hash;
                        i3cVar.file_reference = I0.file_reference;
                        bj7 bj7Var = j40Var.o2;
                        if (bj7Var != null) {
                            bj7Var.c.add(0, bj7Var.d(I0));
                            bj7Var.e();
                        }
                        j40Var.p2.clear();
                        j40Var.p2.addAll(j40Var.o2.c);
                        j40Var.s1.f();
                        ConnectionsManager.getInstance(j40Var.a).sendRequest(tLMethod, null);
                        return;
                    }
                    ze zeVar = new ze(3, null, j40Var.getContext());
                    zeVar.r(180L);
                    File file = new File(xa7Var.k.attachPath);
                    if (file.exists()) {
                        og4.I(j40Var.a).i0(new sh7(j40Var, zeVar, I0, (byte) 6), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                wie wieVar = j40Var.K0;
                new u41((FrameLayout) j40Var.b, wieVar).o(t41.J, wieVar).j();
                return;
        }
    }
}
