package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fj9 implements pm9 {
    public final byte a;
    public final Object b;

    public fj9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        fjc fjcVar = (fjc) this.b;
        ArrayList arrayList = fjcVar.a0;
        if (i >= 0 && i < arrayList.size()) {
            cjc cjcVar = (cjc) arrayList.get(i);
            long j = cjcVar.a;
            if (j != 0) {
                if (fjcVar.b0 == j) {
                    j = 0;
                }
                fjcVar.b0 = j;
            } else {
                if (cjcVar.b.equals(fjcVar.c0)) {
                    bool = null;
                } else {
                    bool = cjcVar.b;
                }
                fjcVar.c0 = bool;
            }
            cm.e0(fjcVar.V, new trc((byte) 1));
            fjcVar.l(false);
            fjcVar.n();
        }
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        epc epcVar = (epc) this.b;
        gn9 adapter = epcVar.n.getAdapter();
        smb smbVar = epcVar.w;
        if (adapter == smbVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) smbVar.O.get(i);
        } else {
            dpc dpcVar = epcVar.s;
            if (i < dpcVar.x) {
                stickerSetCovered = (TLRPC.StickerSetCovered) dpcVar.f.get(i);
            } else {
                stickerSetCovered = null;
            }
        }
        if (stickerSetCovered != null) {
            epcVar.b(stickerSetCovered.set, null);
        }
    }

    @Override
    public final void d(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj9.d(int, android.view.View):void");
    }
}
