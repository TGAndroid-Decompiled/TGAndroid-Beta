package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class r4b implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final TLObject h;
    public final TLObject n;
    public final Object r;

    public r4b(o5b o5bVar, boolean[] zArr, TL_stars.StarGift starGift, boolean z, boolean z2, long j, TLRPC.TL_textWithEntities tL_textWithEntities, sca scaVar) {
        this.e = o5bVar;
        this.f = zArr;
        this.h = starGift;
        this.b = z;
        this.d = z2;
        this.c = j;
        this.n = tL_textWithEntities;
        this.r = scaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r4b.run():void");
    }

    public r4b(xjb xjbVar, TLObject tLObject, yae yaeVar, boolean z, long j, boolean z2, TLRPC.TL_error tL_error, ghb ghbVar) {
        this.e = xjbVar;
        this.f = tLObject;
        this.h = yaeVar;
        this.b = z;
        this.c = j;
        this.d = z2;
        this.n = tL_error;
        this.r = ghbVar;
    }
}
