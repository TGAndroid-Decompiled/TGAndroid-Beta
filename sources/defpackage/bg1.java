package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class bg1 implements RequestDelegate {
    public final byte a;
    public final xg1 b;

    public bg1(xg1 xg1Var, byte b) {
        this.a = b;
        this.b = xg1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final xg1 xg1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    pl.e3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            xg1 xg1Var2 = xg1Var;
                            switch (b2) {
                                case 0:
                                    xg1Var2.V0(tL_channels_adminLogResults2);
                                    return;
                                default:
                                    xg1Var2.W0(tL_channels_adminLogResults2);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                xg1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    xg1Var.getMessagesController().k4(arrayList2, false);
                    return;
                }
                return;
            case 2:
                xg1Var.getClass();
                pl.e3(new y31(xg1Var, tLObject, (byte) 19));
                return;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    pl.e3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            xg1 xg1Var2 = xg1Var;
                            switch (b2) {
                                case 0:
                                    xg1Var2.V0(tL_channels_adminLogResults22);
                                    return;
                                default:
                                    xg1Var2.W0(tL_channels_adminLogResults22);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            default:
                pl.e3(new sv0(xg1Var, tL_error, tLObject, (byte) 16));
                return;
        }
    }
}
