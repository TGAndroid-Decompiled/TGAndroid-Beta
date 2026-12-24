package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class kg1 implements RequestDelegate {
    public final byte a;
    public final fh1 b;

    public kg1(fh1 fh1Var, byte b) {
        this.a = b;
        this.b = fh1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final fh1 fh1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    bm.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            fh1 fh1Var2 = fh1Var;
                            switch (b2) {
                                case 0:
                                    fh1Var2.W0(tL_channels_adminLogResults2);
                                    return;
                                default:
                                    fh1Var2.X0(tL_channels_adminLogResults2);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                fh1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    fh1Var.getMessagesController().m4(arrayList2, false);
                    return;
                }
                return;
            case 2:
                fh1Var.getClass();
                bm.g3(new f41(fh1Var, tLObject, (byte) 20));
                return;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    bm.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            fh1 fh1Var2 = fh1Var;
                            switch (b2) {
                                case 0:
                                    fh1Var2.W0(tL_channels_adminLogResults22);
                                    return;
                                default:
                                    fh1Var2.X0(tL_channels_adminLogResults22);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            default:
                bm.g3(new tw0(fh1Var, tL_error, tLObject, (byte) 15));
                return;
        }
    }
}
