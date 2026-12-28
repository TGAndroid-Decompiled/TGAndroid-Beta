package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
public final class sea implements Runnable {
    public final vfa a;
    public final gxd b;
    public final long c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final xo6 h;
    public final ArrayList n;
    public final ArrayList r;
    public final xa7 s;
    public final cic w;

    public sea(int i, long j, xo6 xo6Var, xa7 xa7Var, vfa vfaVar, cic cicVar, gxd gxdVar, ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2) {
        this.a = vfaVar;
        this.b = gxdVar;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.h = xo6Var;
        this.n = arrayList;
        this.r = arrayList2;
        this.s = xa7Var;
        this.w = cicVar;
    }

    @Override
    public final void run() {
        final vfa vfaVar = this.a;
        ConnectionsManager connectionsManager = vfaVar.getConnectionsManager();
        final int i = this.d;
        final long j = this.c;
        final xo6 xo6Var = this.h;
        final xa7 xa7Var = this.s;
        final cic cicVar = this.w;
        final gxd gxdVar = this.b;
        final ArrayList arrayList = this.n;
        final ArrayList arrayList2 = this.r;
        final boolean z = this.e;
        final boolean z2 = this.f;
        connectionsManager.sendRequest(gxdVar, new RequestDelegate() {
            @Override
            public final void run(org.telegram.tgnet.TLObject r33, org.telegram.tgnet.TLRPC.TL_error r34) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.gfa.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
            }
        }, 68);
    }
}
