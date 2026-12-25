package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
public final class boa implements Runnable {
    public final epa a;
    public final TLMethod_messages_forwardMessages b;
    public final long c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final jv6 h;
    public final ArrayList n;
    public final ArrayList r;
    public final qh7 s;
    public final TLRPC.Peer w;

    public boa(int i, long j, jv6 jv6Var, qh7 qh7Var, epa epaVar, ArrayList arrayList, ArrayList arrayList2, TLRPC.Peer peer, TLMethod_messages_forwardMessages tLMethod_messages_forwardMessages, boolean z, boolean z2) {
        this.a = epaVar;
        this.b = tLMethod_messages_forwardMessages;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.h = jv6Var;
        this.n = arrayList;
        this.r = arrayList2;
        this.s = qh7Var;
        this.w = peer;
    }

    @Override
    public final void run() {
        final epa epaVar = this.a;
        ConnectionsManager connectionsManager = epaVar.getConnectionsManager();
        final int i = this.d;
        final long j = this.c;
        final jv6 jv6Var = this.h;
        final qh7 qh7Var = this.s;
        final ArrayList arrayList = this.n;
        final ArrayList arrayList2 = this.r;
        final TLRPC.Peer peer = this.w;
        final TLMethod_messages_forwardMessages tLMethod_messages_forwardMessages = this.b;
        final boolean z = this.e;
        final boolean z2 = this.f;
        connectionsManager.sendRequest(tLMethod_messages_forwardMessages, new RequestDelegate() {
            @Override
            public final void run(org.telegram.tgnet.TLObject r33, org.telegram.tgnet.TLRPC.TL_error r34) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.ooa.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
            }
        }, 68);
    }
}
