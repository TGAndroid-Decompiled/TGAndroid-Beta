package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class dc9 implements of9 {
    public final byte a;
    public final Object b;

    public dc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        lac lacVar = (lac) this.b;
        ArrayList arrayList = lacVar.U;
        if (i >= 0 && i < arrayList.size()) {
            iac iacVar = (iac) arrayList.get(i);
            long j = iacVar.a;
            if (j != 0) {
                if (lacVar.V == j) {
                    j = 0;
                }
                lacVar.V = j;
            } else {
                if (iacVar.b.equals(lacVar.W)) {
                    bool = null;
                } else {
                    bool = iacVar.b;
                }
                lacVar.W = bool;
            }
            bm.e0(lacVar.S, new tic((byte) 1));
            lacVar.l(false);
            lacVar.n();
        }
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        dgc dgcVar = (dgc) this.b;
        fg9 adapter = dgcVar.n.getAdapter();
        teb tebVar = dgcVar.w;
        if (adapter == tebVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) tebVar.L.get(i);
        } else {
            cgc cgcVar = dgcVar.s;
            if (i < cgcVar.x) {
                stickerSetCovered = (TLRPC.StickerSetCovered) cgcVar.f.get(i);
            } else {
                stickerSetCovered = null;
            }
        }
        if (stickerSetCovered != null) {
            dgcVar.b(stickerSetCovered.set, null);
        }
    }

    @Override
    public final void c(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc9.c(int, android.view.View):void");
    }
}
