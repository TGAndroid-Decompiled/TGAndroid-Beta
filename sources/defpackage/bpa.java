package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
public final class bpa implements Runnable {
    public final eqa a;
    public final TLMethod_messages_forwardMessages b;
    public final long c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final mv6 h;
    public final ArrayList n;
    public final ArrayList r;
    public final fi7 s;
    public final TLRPC.Peer w;

    public bpa(int i, long j, mv6 mv6Var, fi7 fi7Var, eqa eqaVar, ArrayList arrayList, ArrayList arrayList2, TLRPC.Peer peer, TLMethod_messages_forwardMessages tLMethod_messages_forwardMessages, boolean z, boolean z2) {
        this.a = eqaVar;
        this.b = tLMethod_messages_forwardMessages;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.h = mv6Var;
        this.n = arrayList;
        this.r = arrayList2;
        this.s = fi7Var;
        this.w = peer;
    }

    @Override
    public final void run() {
        final eqa eqaVar = this.a;
        ConnectionsManager connectionsManager = eqaVar.getConnectionsManager();
        final int i = this.d;
        final long j = this.c;
        final mv6 mv6Var = this.h;
        final fi7 fi7Var = this.s;
        final ArrayList arrayList = this.n;
        final ArrayList arrayList2 = this.r;
        final TLRPC.Peer peer = this.w;
        final TLMethod_messages_forwardMessages tLMethod_messages_forwardMessages = this.b;
        final boolean z = this.e;
        final boolean z2 = this.f;
        connectionsManager.sendRequest(tLMethod_messages_forwardMessages, new RequestDelegate() {
            @Override
            public final void run(org.telegram.tgnet.TLObject r33, org.telegram.tgnet.TLRPC.TL_error r34) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.opa.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
            }
        }, 68);
    }
}
