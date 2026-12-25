package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class di1 implements RequestDelegate {
    public final byte a;
    public final yi1 b;

    public di1(yi1 yi1Var, byte b) {
        this.a = b;
        this.b = yi1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final yi1 yi1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            yi1 yi1Var2 = yi1Var;
                            switch (b2) {
                                case 0:
                                    yi1Var2.d1(tL_channels_adminLogResults2);
                                    return;
                                default:
                                    yi1Var2.e1(tL_channels_adminLogResults2);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                yi1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    yi1Var.getMessagesController().p4(arrayList2, false);
                    return;
                }
                return;
            case 2:
                yi1Var.getClass();
                cn.g3(new f31(yi1Var, tLObject, (byte) 22));
                return;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            yi1 yi1Var2 = yi1Var;
                            switch (b2) {
                                case 0:
                                    yi1Var2.d1(tL_channels_adminLogResults22);
                                    return;
                                default:
                                    yi1Var2.e1(tL_channels_adminLogResults22);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            default:
                cn.g3(new jy0(yi1Var, tL_error, tLObject, (byte) 15));
                return;
        }
    }
}
