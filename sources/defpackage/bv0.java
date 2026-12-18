package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class bv0 implements RequestDelegate {
    public final byte a;
    public final hv0 b;

    public bv0(hv0 hv0Var, byte b) {
        this.a = b;
        this.b = hv0Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final hv0 hv0Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        hv0 hv0Var2 = hv0Var;
                        switch (b2) {
                            case 0:
                                hv0Var2.j = new ArrayList();
                                hv0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        hv0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    ep7.s1(hv0Var2.a).k4(hv0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = hv0Var2.a;
                                hv0Var2.l = new ArrayList();
                                hv0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    ep7.s1(i2).d4(messages_chats.chats, false);
                                    hv0Var2.l.addAll(messages_chats.chats);
                                }
                                v18.f(i2).k(242, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            default:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        hv0 hv0Var2 = hv0Var;
                        switch (b2) {
                            case 0:
                                hv0Var2.j = new ArrayList();
                                hv0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        hv0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    ep7.s1(hv0Var2.a).k4(hv0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = hv0Var2.a;
                                hv0Var2.l = new ArrayList();
                                hv0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    ep7.s1(i2).d4(messages_chats.chats, false);
                                    hv0Var2.l.addAll(messages_chats.chats);
                                }
                                v18.f(i2).k(242, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
