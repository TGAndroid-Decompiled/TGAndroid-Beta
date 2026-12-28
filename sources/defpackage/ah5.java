package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ah5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ah5(c3b c3bVar, x4c x4cVar, long j, long j2, d8f d8fVar) {
        this.d = c3bVar;
        this.e = x4cVar;
        this.b = j;
        this.c = j2;
        this.f = d8fVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((GroupCallMessagesController) obj3).lambda$sendCallMessage$6((zg5) obj2, (GroupCallMessage) obj, this.b, this.c, tLObject, tL_error);
                return;
            default:
                final c3b c3bVar = (c3b) obj3;
                final x4c x4cVar = (x4c) obj2;
                final d8f d8fVar = (d8f) obj;
                final long j = this.b;
                final long j2 = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof yed;
                        c3b c3bVar2 = c3b.this;
                        d8f d8fVar2 = d8fVar;
                        if (z) {
                            yed yedVar = (yed) tLObject2;
                            int i = 0;
                            gj7.w1(c3bVar2.a).q4(yedVar.users, false);
                            ?? tLMethod = new TLMethod();
                            tLMethod.form_id = yedVar.form_id;
                            tLMethod.invoice = x4cVar;
                            ArrayList<mac> arrayList = yedVar.invoice.prices;
                            int size = arrayList.size();
                            long j3 = 0;
                            while (i < size) {
                                mac macVar = arrayList.get(i);
                                i++;
                                j3 += macVar.amount;
                            }
                            ConnectionsManager.getInstance(c3bVar2.a).sendRequest(tLMethod, new rza(c3bVar2, j, j2, d8fVar2, j3));
                            return;
                        }
                        TLRPC.TL_error tL_error2 = tL_error;
                        d8fVar2.a(tL_error2);
                        n41 Z = c3bVar2.i().Z(tL_error2);
                        Z.u = true;
                        Z.j();
                    }
                });
                return;
        }
    }

    public ah5(GroupCallMessagesController groupCallMessagesController, zg5 zg5Var, GroupCallMessage groupCallMessage, long j, long j2) {
        this.d = groupCallMessagesController;
        this.e = zg5Var;
        this.f = groupCallMessage;
        this.b = j;
        this.c = j2;
    }
}
