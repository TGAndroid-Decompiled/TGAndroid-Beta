package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ch5 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ch5(v4b v4bVar, o7c o7cVar, long j, long j2, ubf ubfVar) {
        this.d = v4bVar;
        this.e = o7cVar;
        this.b = j;
        this.c = j2;
        this.f = ubfVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((GroupCallMessagesController) obj3).lambda$sendCallMessage$6((bh5) obj2, (GroupCallMessage) obj, this.b, this.c, tLObject, tL_error);
                return;
            default:
                final v4b v4bVar = (v4b) obj3;
                final o7c o7cVar = (o7c) obj2;
                final ubf ubfVar = (ubf) obj;
                final long j = this.b;
                final long j2 = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof shd;
                        v4b v4bVar2 = v4b.this;
                        ubf ubfVar2 = ubfVar;
                        if (z) {
                            shd shdVar = (shd) tLObject2;
                            int i = 0;
                            mk7.w1(v4bVar2.a).o4(shdVar.users, false);
                            ?? tLMethod = new TLMethod();
                            tLMethod.form_id = shdVar.form_id;
                            tLMethod.invoice = o7cVar;
                            ArrayList<ddc> arrayList = shdVar.invoice.prices;
                            int size = arrayList.size();
                            long j3 = 0;
                            while (i < size) {
                                ddc ddcVar = arrayList.get(i);
                                i++;
                                j3 += ddcVar.amount;
                            }
                            ConnectionsManager.getInstance(v4bVar2.a).sendRequest(tLMethod, new l1b(v4bVar2, j, j2, ubfVar2, j3));
                            return;
                        }
                        TLRPC.TL_error tL_error2 = tL_error;
                        ubfVar2.a(tL_error2);
                        o41 Z = v4bVar2.i().Z(tL_error2);
                        Z.u = true;
                        Z.j();
                    }
                });
                return;
        }
    }

    public ch5(GroupCallMessagesController groupCallMessagesController, bh5 bh5Var, GroupCallMessage groupCallMessage, long j, long j2) {
        this.d = groupCallMessagesController;
        this.e = bh5Var;
        this.f = groupCallMessage;
        this.b = j;
        this.c = j2;
    }
}
