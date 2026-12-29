package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class rba implements nbf {
    public final byte a;
    public final uba b;

    public rba(uba ubaVar, byte b) {
        this.a = b;
        this.b = ubaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                f8f f8fVar = (f8f) obj2;
                uba ubaVar = this.b;
                hk7 hk7Var = ubaVar.Y1;
                f8fVar.J = true;
                int M = nm.M(64.0f);
                arrayList.add(v6f.F(nm.M(64.0f)));
                if (ubaVar.T1 || ubaVar.b2) {
                    M += ubaVar.U0(true, arrayList, fj6.M0(2131753859, null), ubaVar.V1, false, false, -1);
                }
                if (!ubaVar.T1) {
                    if (TextUtils.isEmpty(ubaVar.k2) && !ubaVar.b2) {
                        f8fVar.V();
                        v6f c = v6f.c(1, 2131232041, fj6.M0(2131744025, null));
                        c.r = true;
                        arrayList.add(c);
                        f8fVar.U();
                        M += nm.M(50.0f);
                    }
                    if (!ubaVar.b2 && hk7Var != null) {
                        M += ubaVar.U0(true, arrayList, fj6.M0(2131753858, null), hk7Var.c, hk7Var.f, !hk7Var.e, 2);
                    }
                    String M0 = fj6.M0(2131753861, null);
                    ArrayList arrayList2 = ubaVar.W1;
                    if (!ubaVar.o2 && !ubaVar.n2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int U0 = M + ubaVar.U0(false, arrayList, M0, arrayList2, z, ubaVar.m2, 3);
                    String M02 = fj6.M0(2131753860, null);
                    ArrayList arrayList3 = ubaVar.X1;
                    if (!ubaVar.v2 && !ubaVar.u2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = U0 + ubaVar.U0(false, arrayList, M02, arrayList3, z2, ubaVar.t2, 4);
                }
                int size = arrayList.size();
                if (!ubaVar.T1 && TextUtils.isEmpty(ubaVar.k2) && !ubaVar.b2) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(ubaVar.k2)) {
                        arrayList.add(e32.i(fj6.M0(2131747780, null), fj6.M0(2131747779, null)));
                    } else {
                        String M03 = fj6.M0(2131747779, null);
                        if (ubaVar.k2.length() >= 3) {
                            i2 = 2131747777;
                        } else {
                            i2 = 2131747778;
                        }
                        arrayList.add(e32.i(nm.X2(fj6.a0(null, null, i2, ubaVar.k2)), M03));
                    }
                }
                arrayList.add(v6f.E(null));
                arrayList.add(v6f.F(Math.max(0, nm.M(24.0f) + (((nm.q.y - (nm.M(12.0f) + M)) - nm.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                edd eddVar = (edd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                uba ubaVar2 = this.b;
                ArrayList arrayList4 = ubaVar2.X1;
                ubaVar2.u2 = false;
                ubaVar2.v2 = false;
                if (eddVar != null) {
                    mk7.w1(ubaVar2.a).o4(eddVar.users, false);
                    ArrayList<ntb> arrayList5 = eddVar.results;
                    int size2 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        ntb ntbVar = arrayList5.get(i3);
                        i3++;
                        ntb ntbVar2 = ntbVar;
                        if (ntbVar2 instanceof otb) {
                            otb otbVar = (otb) ntbVar2;
                            if (otbVar.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i4 = ubaVar2.B2;
                                ubaVar2.B2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                tL_message.from_id = tLObject;
                                ukc ukcVar = tL_message.peer_id;
                                long e = t9f.h(ubaVar2.a).e();
                                tLObject.user_id = e;
                                ukcVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = otbVar.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new dc7(ubaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    ubaVar2.s2 = eddVar.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(ubaVar2.s2)) {
                        z3 = true;
                    }
                    ubaVar2.t2 = z3;
                    ubaVar2.i2.O(true);
                    return;
                }
                ubaVar2.i2.O(true);
                return;
        }
    }
}
