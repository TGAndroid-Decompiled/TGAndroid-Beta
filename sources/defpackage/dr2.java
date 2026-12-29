package defpackage;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class dr2 {
    public static SpannableStringBuilder a(dc7 dc7Var, String str, String str2, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TLRPC.Message message = dc7Var.k;
        eec eecVar = (eec) message.action;
        if (gj3.n(message.peer_id) == gj3.n(message.from_id)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (eecVar.community_id == 0) {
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
                return nm.X2(fj6.M0(i6, null));
            }
            if (z2) {
                i5 = 2131751793;
            } else if (z) {
                i5 = 2131751787;
            } else {
                i5 = 2131751781;
            }
            return nm.X2(fj6.a0(null, null, i5, str));
        } else if (dc7Var.b4()) {
            if (z4) {
                if (z2) {
                    i4 = 2131751789;
                } else if (z) {
                    i4 = 2131751783;
                } else {
                    i4 = 2131751777;
                }
                return nm.X2(fj6.M0(i4, null));
            }
            if (z2) {
                i3 = 2131751790;
            } else if (z) {
                i3 = 2131751784;
            } else {
                i3 = 2131751778;
            }
            return nm.X2(fj6.a0(null, null, i3, str));
        } else if (z4) {
            if (z2) {
                i2 = 2131751792;
            } else if (z) {
                i2 = 2131751786;
            } else {
                i2 = 2131751780;
            }
            return nm.X2(fj6.a0(null, null, i2, str2));
        } else {
            if (z2) {
                i = 2131751794;
            } else if (z) {
                i = 2131751788;
            } else {
                i = 2131751782;
            }
            return nm.X2(fj6.a0(null, null, i, str2, str));
        }
    }

    public static int b(int i, long j) {
        bxb O0;
        long j2;
        k2d k2dVar;
        dxb P0;
        ArrayList<uzb> arrayList;
        g0c g0cVar = null;
        if (j > 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
            if (b2 == null) {
                return 0;
            }
            j2 = b2.linked_community_id;
            k2dVar = b2;
            O0 = null;
        } else {
            O0 = mk7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                return 0;
            }
            j2 = O0.linked_community_id;
            k2dVar = null;
        }
        if (j2 != 0 && (P0 = mk7.w1(i).P0(j2)) != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                uzb uzbVar = arrayList.get(i2);
                i2++;
                uzb uzbVar2 = uzbVar;
                if (gj3.n(uzbVar2.peer) == j) {
                    if (k2dVar != null) {
                        g0cVar = mk7.w1(i).U0(k2dVar.id);
                    }
                    return c(O0, uzbVar2, g0cVar, k2dVar);
                }
            }
        }
        return 0;
    }

    public static int c(bxb bxbVar, uzb uzbVar, g0c g0cVar, k2d k2dVar) {
        if (k2dVar != null) {
            if (g0cVar == null) {
                return 2;
            }
        } else if (bxbVar != null) {
            if (!qe2.j0(bxbVar)) {
                if (!qe2.t0(bxbVar) && !uzbVar.can_view_history) {
                    if (uvg.a(uzbVar.flags, 1) && !uzbVar.visible) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr2.d(int, long, org.telegram.ui.ActionBar.e):void");
    }

    public static void e(ze[] zeVarArr, e eVar, int i, bxb bxbVar) {
        if (zeVarArr[0] != null) {
            return;
        }
        mk7 w1 = mk7.w1(i);
        e eVar2 = new e(zeVarArr, eVar, i, bxbVar, (byte) 5);
        ?? tLMethod = new TLMethod();
        tLMethod.for_community_peer = true;
        int sendRequestTyped = w1.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new kg2(w1, eVar2, (byte) 29));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        ze zeVar = new ze(3, null, eVar.getContext());
        zeVarArr[0] = zeVar;
        zeVar.r(500L);
        zeVarArr[0].setOnCancelListener(new vq2(i, sendRequestTyped, zeVarArr, (byte) 0));
    }

    public static void f(v41 v41Var, int i, boolean z) {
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
            M0 = fj6.M0(2131751866, null);
        } else if (i == 1) {
            if (z) {
                i4 = 2131751865;
            } else {
                i4 = 2131751864;
            }
            M0 = fj6.M0(i4, null);
        } else {
            M0 = fj6.M0(2131751863, null);
        }
        v41Var.G(i2, i3, M0).j();
    }
}
