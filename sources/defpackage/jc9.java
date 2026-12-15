package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jc9 implements uf9 {
    public final byte a;
    public final Object b;

    public jc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        Boolean bool;
        wac wacVar = (wac) this.b;
        ArrayList arrayList = wacVar.U;
        if (i >= 0 && i < arrayList.size()) {
            tac tacVar = (tac) arrayList.get(i);
            long j = tacVar.a;
            if (j != 0) {
                if (wacVar.V == j) {
                    j = 0;
                }
                wacVar.V = j;
            } else {
                if (tacVar.b.equals(wacVar.W)) {
                    bool = null;
                } else {
                    bool = tacVar.b;
                }
                wacVar.W = bool;
            }
            bm.e0(wacVar.S, new ejc((byte) 1));
            wacVar.l(false);
            wacVar.n();
        }
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        ogc ogcVar = (ogc) this.b;
        lg9 adapter = ogcVar.n.getAdapter();
        afb afbVar = ogcVar.w;
        if (adapter == afbVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) afbVar.L.get(i);
        } else {
            ngc ngcVar = ogcVar.s;
            if (i < ngcVar.x) {
                stickerSetCovered = (TLRPC.StickerSetCovered) ngcVar.f.get(i);
            } else {
                stickerSetCovered = null;
            }
        }
        if (stickerSetCovered != null) {
            ogcVar.b(stickerSetCovered.set, null);
        }
    }

    @Override
    public final void c(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc9.c(int, android.view.View):void");
    }
}
