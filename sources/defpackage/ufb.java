package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ufb implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final TLObject h;
    public final TLObject n;
    public final Object r;

    public ufb(sgb sgbVar, boolean[] zArr, TL_stars.StarGift starGift, boolean z, boolean z2, long j, TLRPC.TL_textWithEntities tL_textWithEntities, uma umaVar) {
        this.e = sgbVar;
        this.f = zArr;
        this.h = starGift;
        this.b = z;
        this.d = z2;
        this.c = j;
        this.n = tL_textWithEntities;
        this.r = umaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ufb.run():void");
    }

    public ufb(lvb lvbVar, TLObject tLObject, bjd bjdVar, boolean z, long j, boolean z2, TLRPC.TL_error tL_error, tcb tcbVar) {
        this.e = lvbVar;
        this.f = tLObject;
        this.h = bjdVar;
        this.b = z;
        this.c = j;
        this.d = z2;
        this.n = tL_error;
        this.r = tcbVar;
    }
}
