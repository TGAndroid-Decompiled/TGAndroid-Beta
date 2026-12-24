package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class aw0 implements RequestDelegate {
    public final byte a;
    public final gw0 b;

    public aw0(gw0 gw0Var, byte b) {
        this.a = b;
        this.b = gw0Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final gw0 gw0Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        gw0 gw0Var2 = gw0Var;
                        switch (b2) {
                            case 0:
                                gw0Var2.j = new ArrayList();
                                gw0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        gw0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    pq7.v1(gw0Var2.a).o4(gw0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = gw0Var2.a;
                                gw0Var2.l = new ArrayList();
                                gw0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    pq7.v1(i2).h4(messages_chats.chats, false);
                                    gw0Var2.l.addAll(messages_chats.chats);
                                }
                                j38.f(i2).k(245, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        gw0 gw0Var2 = gw0Var;
                        switch (b2) {
                            case 0:
                                gw0Var2.j = new ArrayList();
                                gw0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        gw0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    pq7.v1(gw0Var2.a).o4(gw0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = gw0Var2.a;
                                gw0Var2.l = new ArrayList();
                                gw0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    pq7.v1(i2).h4(messages_chats.chats, false);
                                    gw0Var2.l.addAll(messages_chats.chats);
                                }
                                j38.f(i2).k(245, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
