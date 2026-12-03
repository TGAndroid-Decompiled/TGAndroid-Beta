package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class cu0 implements RequestDelegate {
    public final byte a;
    public final iu0 b;

    public cu0(iu0 iu0Var, byte b) {
        this.a = b;
        this.b = iu0Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final iu0 iu0Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        iu0 iu0Var2 = iu0Var;
                        switch (b2) {
                            case 0:
                                iu0Var2.j = new ArrayList();
                                iu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        iu0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    yg7.s1(iu0Var2.a).i4(iu0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = iu0Var2.a;
                                iu0Var2.l = new ArrayList();
                                iu0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    yg7.s1(i2).b4(messages_chats.chats, false);
                                    iu0Var2.l.addAll(messages_chats.chats);
                                }
                                ds7.f(i2).k(240, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            default:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        iu0 iu0Var2 = iu0Var;
                        switch (b2) {
                            case 0:
                                iu0Var2.j = new ArrayList();
                                iu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        iu0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    yg7.s1(iu0Var2.a).i4(iu0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = iu0Var2.a;
                                iu0Var2.l = new ArrayList();
                                iu0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    yg7.s1(i2).b4(messages_chats.chats, false);
                                    iu0Var2.l.addAll(messages_chats.chats);
                                }
                                ds7.f(i2).k(240, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
