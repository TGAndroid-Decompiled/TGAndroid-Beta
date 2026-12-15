package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class ng1 implements RequestDelegate {
    public final byte a;
    public final ih1 b;

    public ng1(ih1 ih1Var, byte b) {
        this.a = b;
        this.b = ih1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ih1 ih1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            ih1 ih1Var2 = ih1Var;
                            switch (b2) {
                                case 0:
                                    ih1Var2.W0(tL_channels_adminLogResults2);
                                    return;
                                default:
                                    ih1Var2.X0(tL_channels_adminLogResults2);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                ih1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    ih1Var.getMessagesController().k4(arrayList2, false);
                    return;
                }
                return;
            case 2:
                ih1Var.getClass();
                bm.f3(new i41(ih1Var, tLObject, (byte) 20));
                return;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            ih1 ih1Var2 = ih1Var;
                            switch (b2) {
                                case 0:
                                    ih1Var2.W0(tL_channels_adminLogResults22);
                                    return;
                                default:
                                    ih1Var2.X0(tL_channels_adminLogResults22);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            default:
                bm.f3(new xw0(ih1Var, tL_error, tLObject, (byte) 15));
                return;
        }
    }
}
