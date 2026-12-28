package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class vu0 implements RequestDelegate {
    public final byte a;
    public final bv0 b;

    public vu0(bv0 bv0Var, byte b) {
        this.a = b;
        this.b = bv0Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bv0 bv0Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        bv0 bv0Var2 = bv0Var;
                        switch (b2) {
                            case 0:
                                bv0Var2.j = new ArrayList();
                                bv0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        bv0Var2.j.add((qzc) vector.objects.get(i));
                                    }
                                    gj7.w1(bv0Var2.a).q4(bv0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = bv0Var2.a;
                                bv0Var2.l = new ArrayList();
                                bv0Var2.k = false;
                                if (tLObject2 instanceof uad) {
                                    uad uadVar = (uad) tLObject2;
                                    gj7.w1(i2).j4(uadVar.chats, false);
                                    bv0Var2.l.addAll(uadVar.chats);
                                }
                                yv7.f(i2).k(245, new Object[0]);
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
                        bv0 bv0Var2 = bv0Var;
                        switch (b2) {
                            case 0:
                                bv0Var2.j = new ArrayList();
                                bv0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        bv0Var2.j.add((qzc) vector.objects.get(i));
                                    }
                                    gj7.w1(bv0Var2.a).q4(bv0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = bv0Var2.a;
                                bv0Var2.l = new ArrayList();
                                bv0Var2.k = false;
                                if (tLObject2 instanceof uad) {
                                    uad uadVar = (uad) tLObject2;
                                    gj7.w1(i2).j4(uadVar.chats, false);
                                    bv0Var2.l.addAll(uadVar.chats);
                                }
                                yv7.f(i2).k(245, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
