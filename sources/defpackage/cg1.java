package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class cg1 implements RequestDelegate {
    public final byte a;
    public final vg1 b;

    public cg1(vg1 vg1Var, byte b) {
        this.a = b;
        this.b = vg1Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final vg1 vg1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final fhd fhdVar = (fhd) tLObject;
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            fhd fhdVar2 = fhdVar;
                            vg1 vg1Var2 = vg1Var;
                            switch (b2) {
                                case 0:
                                    vg1Var2.d1(fhdVar2);
                                    return;
                                default:
                                    vg1Var2.e1(fhdVar2);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                vg1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof s8d) {
                            arrayList2.add((s8d) arrayList.get(i));
                        }
                    }
                    vg1Var.getMessagesController().o4(arrayList2, false);
                    return;
                }
                return;
            case 2:
                vg1Var.getClass();
                pm.h3(new p11(vg1Var, tLObject, (byte) 22));
                return;
            case 3:
                if (tLObject != null) {
                    final fhd fhdVar2 = (fhd) tLObject;
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            fhd fhdVar22 = fhdVar2;
                            vg1 vg1Var2 = vg1Var;
                            switch (b2) {
                                case 0:
                                    vg1Var2.d1(fhdVar22);
                                    return;
                                default:
                                    vg1Var2.e1(fhdVar22);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            default:
                pm.h3(new zv0(vg1Var, jxbVar, tLObject, (byte) 16));
                return;
        }
    }
}
