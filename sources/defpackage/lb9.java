package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class lb9 implements ve9 {
    public final byte a;
    public final Object b;

    public lb9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        pec pecVar = (pec) this.b;
        mf9 adapter = pecVar.n.getAdapter();
        mdb mdbVar = pecVar.w;
        if (adapter == mdbVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) mdbVar.L.get(i);
        } else {
            oec oecVar = pecVar.s;
            if (i < oecVar.x) {
                stickerSetCovered = (TLRPC.StickerSetCovered) oecVar.f.get(i);
            } else {
                stickerSetCovered = null;
            }
        }
        if (stickerSetCovered != null) {
            pecVar.b(stickerSetCovered.set, null);
        }
    }

    @Override
    public final void d(int r29, android.view.View r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb9.d(int, android.view.View):void");
    }
}
