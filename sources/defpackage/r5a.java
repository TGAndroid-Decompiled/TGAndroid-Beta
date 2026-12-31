package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
public final class r5a implements rjf {
    public final byte a;
    public final u5a b;

    public r5a(u5a u5aVar, byte b) {
        this.a = b;
        this.b = u5aVar;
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
                kgf kgfVar = (kgf) obj2;
                u5a u5aVar = this.b;
                bg7 bg7Var = u5aVar.Y1;
                kgfVar.J = true;
                int M = pm.M(64.0f);
                arrayList.add(aff.F(pm.M(64.0f)));
                if (u5aVar.T1 || u5aVar.b2) {
                    M += u5aVar.U0(true, arrayList, rf6.M0(2131753859, null), u5aVar.V1, false, false, -1);
                }
                if (!u5aVar.T1) {
                    if (TextUtils.isEmpty(u5aVar.k2) && !u5aVar.b2) {
                        kgfVar.V();
                        aff c = aff.c(1, 2131232041, rf6.M0(2131744023, null));
                        c.r = true;
                        arrayList.add(c);
                        kgfVar.U();
                        M += pm.M(50.0f);
                    }
                    if (!u5aVar.b2 && bg7Var != null) {
                        M += u5aVar.U0(true, arrayList, rf6.M0(2131753858, null), bg7Var.c, bg7Var.f, !bg7Var.e, 2);
                    }
                    String M0 = rf6.M0(2131753861, null);
                    ArrayList arrayList2 = u5aVar.W1;
                    if (!u5aVar.o2 && !u5aVar.n2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int U0 = M + u5aVar.U0(false, arrayList, M0, arrayList2, z, u5aVar.m2, 3);
                    String M02 = rf6.M0(2131753860, null);
                    ArrayList arrayList3 = u5aVar.X1;
                    if (!u5aVar.v2 && !u5aVar.u2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = U0 + u5aVar.U0(false, arrayList, M02, arrayList3, z2, u5aVar.t2, 4);
                }
                int size = arrayList.size();
                if (!u5aVar.T1 && TextUtils.isEmpty(u5aVar.k2) && !u5aVar.b2) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(u5aVar.k2)) {
                        arrayList.add(a22.i(rf6.M0(2131747780, null), rf6.M0(2131747779, null)));
                    } else {
                        String M03 = rf6.M0(2131747779, null);
                        if (u5aVar.k2.length() >= 3) {
                            i2 = 2131747777;
                        } else {
                            i2 = 2131747778;
                        }
                        arrayList.add(a22.i(pm.X2(rf6.a0(null, null, i2, u5aVar.k2)), M03));
                    }
                }
                arrayList.add(aff.E(null));
                arrayList.add(aff.F(Math.max(0, pm.M(24.0f) + (((pm.q.y - (pm.M(12.0f) + M)) - pm.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                kld kldVar = (kld) obj;
                jxb jxbVar = (jxb) obj2;
                u5a u5aVar2 = this.b;
                ArrayList arrayList4 = u5aVar2.X1;
                u5aVar2.u2 = false;
                u5aVar2.v2 = false;
                if (kldVar != null) {
                    gg7.w1(u5aVar2.a).o4(kldVar.users, false);
                    ArrayList<pmb> arrayList5 = kldVar.results;
                    int size2 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        pmb pmbVar = arrayList5.get(i3);
                        i3++;
                        pmb pmbVar2 = pmbVar;
                        if (pmbVar2 instanceof qmb) {
                            qmb qmbVar = (qmb) pmbVar2;
                            if (qmbVar.document != null) {
                                fac facVar = new fac();
                                facVar.out = true;
                                int i4 = u5aVar2.B2;
                                u5aVar2.B2 = i4 - 1;
                                facVar.id = i4;
                                facVar.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                facVar.from_id = tLObject;
                                bnc bncVar = facVar.peer_id;
                                long e = zhf.h(u5aVar2.a).e();
                                tLObject.user_id = e;
                                bncVar.user_id = e;
                                facVar.date = (int) (System.currentTimeMillis() / 1000);
                                facVar.message = "";
                                mfc mfcVar = new mfc();
                                facVar.media = mfcVar;
                                mfcVar.flags |= 3;
                                mfcVar.document = qmbVar.document;
                                facVar.flags |= 768;
                                arrayList4.add(new z77(u5aVar2.a, facVar, false, true));
                            }
                        }
                    }
                    u5aVar2.s2 = kldVar.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(u5aVar2.s2)) {
                        z3 = true;
                    }
                    u5aVar2.t2 = z3;
                    u5aVar2.i2.O(true);
                    return;
                }
                u5aVar2.i2.O(true);
                return;
        }
    }
}
