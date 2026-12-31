package defpackage;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public abstract class qoh {
    public static SpannableStringBuilder a(z77 z77Var, String str, String str2, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        fac facVar = z77Var.k;
        mac macVar = (mac) facVar.action;
        if (nth.n(facVar.peer_id) == nth.n(facVar.from_id)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (macVar.community_id == 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3) {
            if (z4) {
                if (z2) {
                    i6 = 2131751791;
                } else if (z) {
                    i6 = 2131751785;
                } else {
                    i6 = 2131751779;
                }
                return pm.X2(rf6.M0(i6, null));
            }
            if (z2) {
                i5 = 2131751793;
            } else if (z) {
                i5 = 2131751787;
            } else {
                i5 = 2131751781;
            }
            return pm.X2(rf6.a0(null, null, i5, str));
        } else if (z77Var.b4()) {
            if (z4) {
                if (z2) {
                    i4 = 2131751789;
                } else if (z) {
                    i4 = 2131751783;
                } else {
                    i4 = 2131751777;
                }
                return pm.X2(rf6.M0(i4, null));
            }
            if (z2) {
                i3 = 2131751790;
            } else if (z) {
                i3 = 2131751784;
            } else {
                i3 = 2131751778;
            }
            return pm.X2(rf6.a0(null, null, i3, str));
        } else if (z4) {
            if (z2) {
                i2 = 2131751792;
            } else if (z) {
                i2 = 2131751786;
            } else {
                i2 = 2131751780;
            }
            return pm.X2(rf6.a0(null, null, i2, str2));
        } else {
            if (z2) {
                i = 2131751794;
            } else if (z) {
                i = 2131751788;
            } else {
                i = 2131751782;
            }
            return pm.X2(rf6.a0(null, null, i, str2, str));
        }
    }

    public static int b(int i, long j) {
        iqb O0;
        long j2;
        s8d s8dVar;
        lqb P0;
        ArrayList<eub> arrayList;
        qub qubVar = null;
        if (j > 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            if (b2 == null) {
                return 0;
            }
            j2 = b2.linked_community_id;
            s8dVar = b2;
            O0 = null;
        } else {
            O0 = gg7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                return 0;
            }
            j2 = O0.linked_community_id;
            s8dVar = null;
        }
        if (j2 != 0 && (P0 = gg7.w1(i).P0(j2)) != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                eub eubVar = arrayList.get(i2);
                i2++;
                eub eubVar2 = eubVar;
                if (nth.n(eubVar2.peer) == j) {
                    if (s8dVar != null) {
                        qubVar = gg7.w1(i).U0(s8dVar.id);
                    }
                    return c(O0, eubVar2, qubVar, s8dVar);
                }
            }
        }
        return 0;
    }

    public static int c(iqb iqbVar, eub eubVar, qub qubVar, s8d s8dVar) {
        if (s8dVar != null) {
            if (qubVar == null) {
                return 2;
            }
        } else if (iqbVar != null) {
            if (!gd2.j0(iqbVar)) {
                if (!gd2.t0(iqbVar) && !eubVar.can_view_history) {
                    if (o3h.a(eubVar.flags, 1) && !eubVar.visible) {
                        return 4;
                    }
                    return 3;
                }
                return 2;
            }
        } else {
            return 0;
        }
        return 1;
    }

    public static void d(int r8, long r9, org.telegram.ui.ActionBar.e r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qoh.d(int, long, org.telegram.ui.ActionBar.e):void");
    }

    public static void e(bf[] bfVarArr, e eVar, int i, iqb iqbVar) {
        if (bfVarArr[0] != null) {
            return;
        }
        gg7 w1 = gg7.w1(i);
        e eVar2 = new e(bfVarArr, eVar, i, iqbVar, (byte) 5);
        ?? tLMethod = new TLMethod();
        tLMethod.for_community_peer = true;
        int sendRequestTyped = w1.getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new ye2(w1, eVar2, (byte) 29));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        bf bfVar = new bf(3, null, eVar.getContext());
        bfVarArr[0] = bfVar;
        bfVar.r(500L);
        bfVarArr[0].setOnCancelListener(new gp2(i, sendRequestTyped, bfVarArr, (byte) 0));
    }

    public static void f(j41 j41Var, int i, boolean z) {
        int i2;
        int i3;
        String M0;
        int i4;
        if (i == 2) {
            i2 = 2131624305;
            i3 = 24;
        } else {
            i2 = 2131623990;
            i3 = 36;
        }
        if (i == 0) {
            M0 = rf6.M0(2131751866, null);
        } else if (i == 1) {
            if (z) {
                i4 = 2131751865;
            } else {
                i4 = 2131751864;
            }
            M0 = rf6.M0(i4, null);
        } else {
            M0 = rf6.M0(2131751863, null);
        }
        j41Var.G(i2, i3, M0).j();
    }
}
