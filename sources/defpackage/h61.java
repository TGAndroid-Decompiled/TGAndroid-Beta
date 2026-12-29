package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class h61 implements RequestDelegate {
    public final byte a;
    public final j61 b;

    public h61(j61 j61Var, byte b) {
        this.a = b;
        this.b = j61Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final j61 j61Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        j61 j61Var2 = j61Var;
                        switch (b2) {
                            case 0:
                                int i = j61Var2.a;
                                if (tLObject2 instanceof eub) {
                                    eub eubVar = (eub) tLObject2;
                                    j61Var2.b.add(eubVar);
                                    ex7.f(i).k(128, new Object[0]);
                                    ex7.f(i).k(129, eubVar);
                                    j61Var2.f();
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = j61Var2.b;
                                int i2 = j61Var2.a;
                                if (tLObject2 instanceof u5d) {
                                    u5d u5dVar = (u5d) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(u5dVar.links);
                                    mk7.w1(i2).o4(u5dVar.users, false);
                                    mk7.w1(i2).h4(u5dVar.chats, false);
                                    cn7.c0(i2).s1(u5dVar.users, u5dVar.chats, true, true);
                                    ex7.f(i2).k(128, new Object[0]);
                                    j61Var2.f();
                                } else {
                                    ug4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                j61Var2.c = false;
                                j61Var2.d = true;
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        j61 j61Var2 = j61Var;
                        switch (b2) {
                            case 0:
                                int i = j61Var2.a;
                                if (tLObject2 instanceof eub) {
                                    eub eubVar = (eub) tLObject2;
                                    j61Var2.b.add(eubVar);
                                    ex7.f(i).k(128, new Object[0]);
                                    ex7.f(i).k(129, eubVar);
                                    j61Var2.f();
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = j61Var2.b;
                                int i2 = j61Var2.a;
                                if (tLObject2 instanceof u5d) {
                                    u5d u5dVar = (u5d) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(u5dVar.links);
                                    mk7.w1(i2).o4(u5dVar.users, false);
                                    mk7.w1(i2).h4(u5dVar.chats, false);
                                    cn7.c0(i2).s1(u5dVar.users, u5dVar.chats, true, true);
                                    ex7.f(i2).k(128, new Object[0]);
                                    j61Var2.f();
                                } else {
                                    ug4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                j61Var2.c = false;
                                j61Var2.d = true;
                                return;
                        }
                    }
                });
                return;
        }
    }
}
