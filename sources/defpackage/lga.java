package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
public final class lga implements Runnable {
    public final oha a;
    public final b0e b;
    public final long c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final sp6 h;
    public final ArrayList n;
    public final ArrayList r;
    public final dc7 s;
    public final ukc w;

    public lga(int i, long j, sp6 sp6Var, dc7 dc7Var, oha ohaVar, ukc ukcVar, b0e b0eVar, ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2) {
        this.a = ohaVar;
        this.b = b0eVar;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.h = sp6Var;
        this.n = arrayList;
        this.r = arrayList2;
        this.s = dc7Var;
        this.w = ukcVar;
    }

    @Override
    public final void run() {
        final oha ohaVar = this.a;
        ConnectionsManager connectionsManager = ohaVar.getConnectionsManager();
        final int i = this.d;
        final long j = this.c;
        final sp6 sp6Var = this.h;
        final dc7 dc7Var = this.s;
        final ukc ukcVar = this.w;
        final b0e b0eVar = this.b;
        final ArrayList arrayList = this.n;
        final ArrayList arrayList2 = this.r;
        final boolean z = this.e;
        final boolean z2 = this.f;
        connectionsManager.sendRequest(b0eVar, new RequestDelegate() {
            @Override
            public final void run(org.telegram.tgnet.TLObject r33, org.telegram.tgnet.TLRPC.TL_error r34) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.zga.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
            }
        }, 68);
    }
}
