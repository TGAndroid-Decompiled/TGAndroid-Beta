package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class du0 implements RequestDelegate {
    public final byte a;
    public final ju0 b;

    public du0(ju0 ju0Var, byte b) {
        this.a = b;
        this.b = ju0Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ju0 ju0Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ju0 ju0Var2 = ju0Var;
                        switch (b2) {
                            case 0:
                                ju0Var2.j = new ArrayList();
                                ju0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        ju0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    ah7.s1(ju0Var2.a).k4(ju0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = ju0Var2.a;
                                ju0Var2.l = new ArrayList();
                                ju0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    ah7.s1(i2).d4(messages_chats.chats, false);
                                    ju0Var2.l.addAll(messages_chats.chats);
                                }
                                es7.f(i2).k(240, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ju0 ju0Var2 = ju0Var;
                        switch (b2) {
                            case 0:
                                ju0Var2.j = new ArrayList();
                                ju0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        ju0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    ah7.s1(ju0Var2.a).k4(ju0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = ju0Var2.a;
                                ju0Var2.l = new ArrayList();
                                ju0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    ah7.s1(i2).d4(messages_chats.chats, false);
                                    ju0Var2.l.addAll(messages_chats.chats);
                                }
                                es7.f(i2).k(240, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
