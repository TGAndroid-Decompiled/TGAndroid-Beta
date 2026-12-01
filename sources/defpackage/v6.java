package defpackage;

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class v6 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public v6(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        z97 z97Var;
        boolean z;
        int i;
        int i2;
        byte b = this.a;
        boolean z2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                if (r7Var.y() && z2) {
                    if (!r7Var.U) {
                        r7Var.U = true;
                        r7Var.r();
                    } else {
                        return;
                    }
                }
                r6 r6Var = r7Var.c;
                if (r6Var != null) {
                    r6Var.o(((Integer) view.getTag()).intValue());
                    return;
                }
                m7 m7Var = r7Var.Q;
                if (m7Var != null) {
                    m7Var.k(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i3 = ChatActivityEnterView.X7;
                bw1 bw1Var = chatActivityEnterView.p6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView.E1();
                if (!z2 && (z97Var = chatActivityEnterView.M0) != null) {
                    z97Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.o6 = !E1;
                gl.r(bw1Var);
                gl.e3(bw1Var, 500L);
                return;
            case 2:
                j22 j22Var = (j22) obj;
                e eVar = j22Var.k1;
                if (j22Var.Z1 != 0) {
                    j22Var.d3.L();
                    j22Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                ce8 ce8Var = new ce8(hashMap, arrayList, 0, true, (ov1) eVar);
                v12 v12Var = new v12(j22Var, hashMap, arrayList);
                ud8 ud8Var = ce8Var.a;
                ud8Var.t0 = v12Var;
                ud8 ud8Var2 = ce8Var.b;
                ud8Var2.t0 = v12Var;
                ud8Var.u0 = new sq3(ce8Var);
                ud8Var2.u0 = new th4(ce8Var, (byte) 28);
                int i4 = j22Var.W2;
                boolean z3 = j22Var.X2;
                ud8Var.k0(i4, z3);
                ud8Var2.k0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(ce8Var);
                } else {
                    eVar.presentFragment(ce8Var);
                }
                j22Var.dismiss();
                return;
            case 3:
                stb stbVar = (stb) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    rb2 rb2Var = ((rb2[]) stbVar.b)[i5];
                    qb2 qb2Var = (qb2) rb2Var.d;
                    if (rb2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qb2Var.a(z, true);
                }
                wja.l1 = z2;
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", wja.l1);
                edit.apply();
                or7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                y86 y86Var = (y86) obj;
                if (!z2) {
                    bqb bqbVar = y86Var.n;
                    if (bqbVar != null && bqbVar.e.h) {
                        int i6 = -y86Var.N;
                        y86Var.N = i6;
                        gl.B3(i6, bqbVar, null);
                        return;
                    }
                    bqb bqbVar2 = (bqb) view;
                    boolean z4 = bqbVar2.e.h;
                    bqbVar2.setChecked(!z4);
                    y86Var.e0(z4);
                    bqb bqbVar3 = y86Var.n;
                    if (bqbVar3 != null) {
                        if (bqbVar2.e.h) {
                            bqbVar3.setChecked(false);
                            y86Var.n.setCheckBoxIcon(2131232533);
                            y86Var.r.setVisibility(8);
                            return;
                        } else if (y86Var.e == null) {
                            bqbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                ya8 ya8Var = (ya8) obj;
                boolean z5 = !z2;
                fg7 s1 = fg7.s1(ya8Var.s2);
                if (s1.R3 != z5) {
                    SharedPreferences.Editor edit2 = s1.Y3.edit();
                    s1.R3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(211, new Object[0]);
                }
                p31 p31Var = new p31(ya8Var.S0, ya8Var.r0);
                if (!z2) {
                    i = 2131744151;
                } else {
                    i = 2131744154;
                }
                String M0 = ue6.M0(i, null);
                if (!z2) {
                    i2 = 2131744152;
                } else {
                    i2 = 2131744155;
                }
                p31Var.I(2131623982, M0, ue6.M0(i2, null)).j();
                sa8 sa8Var = ya8Var.j1;
                if (sa8Var != null) {
                    sa8Var.a();
                    return;
                }
                return;
            default:
                sa8 sa8Var2 = (sa8) obj;
                cd6 cd6Var = cd6.N;
                if (cd6Var != null) {
                    cd6Var.D(!z2);
                }
                sa8 sa8Var3 = sa8Var2.x.j1;
                if (sa8Var3 != null) {
                    sa8Var3.a();
                    return;
                }
                return;
        }
    }
}
