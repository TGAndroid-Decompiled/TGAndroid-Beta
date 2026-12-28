package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class rg1 implements RequestDelegate {
    public final byte a;
    public final jh1 b;

    public rg1(jh1 jh1Var, byte b) {
        this.a = b;
        this.b = jh1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final jh1 jh1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final j6d j6dVar = (j6d) tLObject;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            j6d j6dVar2 = j6dVar;
                            jh1 jh1Var2 = jh1Var;
                            switch (b2) {
                                case 0:
                                    jh1Var2.d1(j6dVar2);
                                    return;
                                default:
                                    jh1Var2.e1(j6dVar2);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                jh1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof qzc) {
                            arrayList2.add((qzc) arrayList.get(i));
                        }
                    }
                    jh1Var.getMessagesController().q4(arrayList2, false);
                    return;
                }
                return;
            case 2:
                jh1Var.getClass();
                nm.h3(new z11(jh1Var, tLObject, (byte) 22));
                return;
            case 3:
                if (tLObject != null) {
                    final j6d j6dVar2 = (j6d) tLObject;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            j6d j6dVar22 = j6dVar2;
                            jh1 jh1Var2 = jh1Var;
                            switch (b2) {
                                case 0:
                                    jh1Var2.d1(j6dVar22);
                                    return;
                                default:
                                    jh1Var2.e1(j6dVar22);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            default:
                nm.h3(new fx0(jh1Var, tL_error, tLObject, (byte) 15));
                return;
        }
    }
}
