package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLRPC;
public final class toa implements Runnable {
    public final wpa a;
    public final e5d b;
    public final long c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final fv6 h;
    public final ArrayList n;
    public final ArrayList r;
    public final vh7 s;
    public final TLRPC.Peer w;

    public toa(int i, long j, fv6 fv6Var, vh7 vh7Var, wpa wpaVar, e5d e5dVar, ArrayList arrayList, ArrayList arrayList2, TLRPC.Peer peer, boolean z, boolean z2) {
        this.a = wpaVar;
        this.b = e5dVar;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.h = fv6Var;
        this.n = arrayList;
        this.r = arrayList2;
        this.s = vh7Var;
        this.w = peer;
    }

    @Override
    public final void run() {
        final wpa wpaVar = this.a;
        ConnectionsManager connectionsManager = wpaVar.getConnectionsManager();
        final int i = this.d;
        final long j = this.c;
        final fv6 fv6Var = this.h;
        final vh7 vh7Var = this.s;
        final e5d e5dVar = this.b;
        final ArrayList arrayList = this.n;
        final ArrayList arrayList2 = this.r;
        final TLRPC.Peer peer = this.w;
        final boolean z = this.e;
        final boolean z2 = this.f;
        connectionsManager.sendRequest(e5dVar, new RequestDelegate() {
            @Override
            public final void run(org.telegram.tgnet.TLObject r33, org.telegram.tgnet.TLRPC.TL_error r34) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.hpa.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
            }
        }, 68);
    }
}
