package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class iu0 implements RequestDelegate {
    public final byte a;
    public final ou0 b;

    public iu0(ou0 ou0Var, byte b) {
        this.a = b;
        this.b = ou0Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ou0 ou0Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ou0 ou0Var2 = ou0Var;
                        switch (b2) {
                            case 0:
                                ou0Var2.j = new ArrayList();
                                ou0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        ou0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    qh7.s1(ou0Var2.a).k4(ou0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = ou0Var2.a;
                                ou0Var2.l = new ArrayList();
                                ou0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    qh7.s1(i2).d4(messages_chats.chats, false);
                                    ou0Var2.l.addAll(messages_chats.chats);
                                }
                                yt7.f(i2).k(242, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            default:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ou0 ou0Var2 = ou0Var;
                        switch (b2) {
                            case 0:
                                ou0Var2.j = new ArrayList();
                                ou0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        ou0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    qh7.s1(ou0Var2.a).k4(ou0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = ou0Var2.a;
                                ou0Var2.l = new ArrayList();
                                ou0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    qh7.s1(i2).d4(messages_chats.chats, false);
                                    ou0Var2.l.addAll(messages_chats.chats);
                                }
                                yt7.f(i2).k(242, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
