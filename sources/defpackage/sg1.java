package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class sg1 implements RequestDelegate {
    public final byte a;
    public final kh1 b;

    public sg1(kh1 kh1Var, byte b) {
        this.a = b;
        this.b = kh1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final kh1 kh1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final d9d d9dVar = (d9d) tLObject;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            d9d d9dVar2 = d9dVar;
                            kh1 kh1Var2 = kh1Var;
                            switch (b2) {
                                case 0:
                                    kh1Var2.d1(d9dVar2);
                                    return;
                                default:
                                    kh1Var2.e1(d9dVar2);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                kh1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof k2d) {
                            arrayList2.add((k2d) arrayList.get(i));
                        }
                    }
                    kh1Var.getMessagesController().o4(arrayList2, false);
                    return;
                }
                return;
            case 2:
                kh1Var.getClass();
                nm.h3(new a21(kh1Var, tLObject, (byte) 22));
                return;
            case 3:
                if (tLObject != null) {
                    final d9d d9dVar2 = (d9d) tLObject;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            d9d d9dVar22 = d9dVar2;
                            kh1 kh1Var2 = kh1Var;
                            switch (b2) {
                                case 0:
                                    kh1Var2.d1(d9dVar22);
                                    return;
                                default:
                                    kh1Var2.e1(d9dVar22);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            default:
                nm.h3(new kw0(kh1Var, tL_error, tLObject, (byte) 16));
                return;
        }
    }
}
