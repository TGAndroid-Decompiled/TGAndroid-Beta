package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class nu0 implements RequestDelegate {
    public final byte a;
    public final tu0 b;

    public nu0(tu0 tu0Var, byte b) {
        this.a = b;
        this.b = tu0Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final tu0 tu0Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        tu0 tu0Var2 = tu0Var;
                        switch (b2) {
                            case 0:
                                tu0Var2.j = new ArrayList();
                                tu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        tu0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    ij7.s1(tu0Var2.a).k4(tu0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = tu0Var2.a;
                                tu0Var2.l = new ArrayList();
                                tu0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    ij7.s1(i2).d4(messages_chats.chats, false);
                                    tu0Var2.l.addAll(messages_chats.chats);
                                }
                                ov7.f(i2).k(242, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        tu0 tu0Var2 = tu0Var;
                        switch (b2) {
                            case 0:
                                tu0Var2.j = new ArrayList();
                                tu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        tu0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    ij7.s1(tu0Var2.a).k4(tu0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = tu0Var2.a;
                                tu0Var2.l = new ArrayList();
                                tu0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    ij7.s1(i2).d4(messages_chats.chats, false);
                                    tu0Var2.l.addAll(messages_chats.chats);
                                }
                                ov7.f(i2).k(242, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
