package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mza implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final TLObject h;
    public final TLObject n;
    public final Object r;

    public mza(l0b l0bVar, boolean[] zArr, fwc fwcVar, boolean z, boolean z2, long j, TLRPC.TL_textWithEntities tL_textWithEntities, k8a k8aVar) {
        this.e = l0bVar;
        this.f = zArr;
        this.h = fwcVar;
        this.b = z;
        this.d = z2;
        this.c = j;
        this.n = tL_textWithEntities;
        this.r = k8aVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mza.run():void");
    }

    public mza(neb nebVar, TLObject tLObject, wme wmeVar, boolean z, long j, boolean z2, jxb jxbVar, jva jvaVar) {
        this.e = nebVar;
        this.f = tLObject;
        this.h = wmeVar;
        this.b = z;
        this.c = j;
        this.d = z2;
        this.n = jxbVar;
        this.r = jvaVar;
    }
}
