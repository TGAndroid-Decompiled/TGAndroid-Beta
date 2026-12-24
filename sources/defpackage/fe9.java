package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fe9 implements ph9 {
    public final byte a;
    public final Object b;

    public fe9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        ldc ldcVar = (ldc) this.b;
        ArrayList arrayList = ldcVar.U;
        if (i >= 0 && i < arrayList.size()) {
            idc idcVar = (idc) arrayList.get(i);
            long j = idcVar.a;
            if (j != 0) {
                if (ldcVar.V == j) {
                    j = 0;
                }
                ldcVar.V = j;
            } else {
                if (idcVar.b.equals(ldcVar.W)) {
                    bool = null;
                } else {
                    bool = idcVar.b;
                }
                ldcVar.W = bool;
            }
            bm.e0(ldcVar.S, new slc((byte) 1));
            ldcVar.l(false);
            ldcVar.n();
        }
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        djc djcVar = (djc) this.b;
        gi9 adapter = djcVar.n.getAdapter();
        ugb ugbVar = djcVar.w;
        if (adapter == ugbVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) ugbVar.L.get(i);
        } else {
            cjc cjcVar = djcVar.s;
            if (i < cjcVar.x) {
                stickerSetCovered = (TLRPC.StickerSetCovered) cjcVar.f.get(i);
            } else {
                stickerSetCovered = null;
            }
        }
        if (stickerSetCovered != null) {
            djcVar.b(stickerSetCovered.set, null);
        }
    }

    @Override
    public final void e(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe9.e(int, android.view.View):void");
    }
}
