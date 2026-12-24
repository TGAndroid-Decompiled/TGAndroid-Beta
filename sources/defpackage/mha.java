package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
public final class mha implements Runnable {
    public final pia a;
    public final TLMethod_messages_forwardMessages b;
    public final long c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final kp6 h;
    public final ArrayList n;
    public final ArrayList r;
    public final fc7 s;
    public final TLRPC.Peer w;

    public mha(int i, long j, kp6 kp6Var, fc7 fc7Var, pia piaVar, ArrayList arrayList, ArrayList arrayList2, TLRPC.Peer peer, TLMethod_messages_forwardMessages tLMethod_messages_forwardMessages, boolean z, boolean z2) {
        this.a = piaVar;
        this.b = tLMethod_messages_forwardMessages;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.h = kp6Var;
        this.n = arrayList;
        this.r = arrayList2;
        this.s = fc7Var;
        this.w = peer;
    }

    @Override
    public final void run() {
        final pia piaVar = this.a;
        ConnectionsManager connectionsManager = piaVar.getConnectionsManager();
        final int i = this.d;
        final long j = this.c;
        final kp6 kp6Var = this.h;
        final fc7 fc7Var = this.s;
        final ArrayList arrayList = this.n;
        final ArrayList arrayList2 = this.r;
        final TLRPC.Peer peer = this.w;
        final TLMethod_messages_forwardMessages tLMethod_messages_forwardMessages = this.b;
        final boolean z = this.e;
        final boolean z2 = this.f;
        connectionsManager.sendRequest(tLMethod_messages_forwardMessages, new RequestDelegate() {
            @Override
            public final void run(org.telegram.tgnet.TLObject r33, org.telegram.tgnet.TLRPC.TL_error r34) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.zha.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
            }
        }, 68);
    }
}
