package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
public final class gaa implements Runnable {
    public final hba a;
    public final c9e b;
    public final long c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final bm6 h;
    public final ArrayList n;
    public final ArrayList r;
    public final z77 s;
    public final bnc w;

    public gaa(int i, long j, bm6 bm6Var, z77 z77Var, hba hbaVar, bnc bncVar, c9e c9eVar, ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2) {
        this.a = hbaVar;
        this.b = c9eVar;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.h = bm6Var;
        this.n = arrayList;
        this.r = arrayList2;
        this.s = z77Var;
        this.w = bncVar;
    }

    @Override
    public final void run() {
        final hba hbaVar = this.a;
        ConnectionsManager connectionsManager = hbaVar.getConnectionsManager();
        final int i = this.d;
        final long j = this.c;
        final bm6 bm6Var = this.h;
        final z77 z77Var = this.s;
        final bnc bncVar = this.w;
        final c9e c9eVar = this.b;
        final ArrayList arrayList = this.n;
        final ArrayList arrayList2 = this.r;
        final boolean z = this.e;
        final boolean z2 = this.f;
        connectionsManager.sendRequest(c9eVar, new RequestDelegate() {
            @Override
            public final void run(org.telegram.tgnet.TLObject r33, defpackage.jxb r34) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.uaa.run(org.telegram.tgnet.TLObject, jxb):void");
            }
        }, 68);
    }
}
