package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ku0 implements RequestDelegate {
    public final byte a;
    public final qu0 b;

    public ku0(qu0 qu0Var, byte b) {
        this.a = b;
        this.b = qu0Var;
    }

    @Override
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final qu0 qu0Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        qu0 qu0Var2 = qu0Var;
                        switch (b2) {
                            case 0:
                                qu0Var2.j = new ArrayList();
                                qu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        qu0Var2.j.add((s8d) vector.objects.get(i));
                                    }
                                    gg7.w1(qu0Var2.a).o4(qu0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = qu0Var2.a;
                                qu0Var2.l = new ArrayList();
                                qu0Var2.k = false;
                                if (tLObject2 instanceof vld) {
                                    vld vldVar = (vld) tLObject2;
                                    gg7.w1(i2).h4(vldVar.chats, false);
                                    qu0Var2.l.addAll(vldVar.chats);
                                }
                                ws7.f(i2).k(245, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        qu0 qu0Var2 = qu0Var;
                        switch (b2) {
                            case 0:
                                qu0Var2.j = new ArrayList();
                                qu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        qu0Var2.j.add((s8d) vector.objects.get(i));
                                    }
                                    gg7.w1(qu0Var2.a).o4(qu0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = qu0Var2.a;
                                qu0Var2.l = new ArrayList();
                                qu0Var2.k = false;
                                if (tLObject2 instanceof vld) {
                                    vld vldVar = (vld) tLObject2;
                                    gg7.w1(i2).h4(vldVar.chats, false);
                                    qu0Var2.l.addAll(vldVar.chats);
                                }
                                ws7.f(i2).k(245, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
