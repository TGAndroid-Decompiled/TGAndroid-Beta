package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class ju0 implements RequestDelegate {
    public final byte a;
    public final pu0 b;

    public ju0(pu0 pu0Var, byte b) {
        this.a = b;
        this.b = pu0Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pu0 pu0Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        pu0 pu0Var2 = pu0Var;
                        switch (b2) {
                            case 0:
                                pu0Var2.j = new ArrayList();
                                pu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        pu0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    pk7.u1(pu0Var2.a).m4(pu0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = pu0Var2.a;
                                pu0Var2.l = new ArrayList();
                                pu0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    pk7.u1(i2).f4(messages_chats.chats, false);
                                    pu0Var2.l.addAll(messages_chats.chats);
                                }
                                xw7.f(i2).k(245, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            default:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        pu0 pu0Var2 = pu0Var;
                        switch (b2) {
                            case 0:
                                pu0Var2.j = new ArrayList();
                                pu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        pu0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    pk7.u1(pu0Var2.a).m4(pu0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = pu0Var2.a;
                                pu0Var2.l = new ArrayList();
                                pu0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    pk7.u1(i2).f4(messages_chats.chats, false);
                                    pu0Var2.l.addAll(messages_chats.chats);
                                }
                                xw7.f(i2).k(245, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
