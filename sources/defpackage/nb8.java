package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class nb8 implements View.OnClickListener {
    public final byte a;
    public final sb8 b;

    public nb8(sb8 sb8Var, byte b) {
        this.a = b;
        this.b = sb8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sb8 sb8Var = this.b;
        switch (b) {
            case 0:
                xb8 xb8Var = sb8Var.x;
                s8b s8bVar = xb8Var.s1.b;
                if (s8bVar != null) {
                    s8bVar.a();
                    xb8Var.b1();
                }
                sb8 sb8Var2 = xb8Var.X0;
                if (sb8Var2 != null) {
                    sb8Var2.a();
                    return;
                }
                return;
            case 1:
                xb8 xb8Var2 = sb8Var.x;
                xb8Var2.o0();
                sb8 sb8Var3 = xb8Var2.X0;
                if (sb8Var3 != null) {
                    sb8Var3.a();
                    return;
                }
                return;
            case 2:
                sb8Var.x.h3.b();
                return;
            case 3:
                xb8 xb8Var3 = sb8Var.x;
                cw6.e0(xb8Var3.g2).S1(xb8Var3.f1);
                xb8Var3.w1.l0(xb8Var3.f1, true, false);
                sb8 sb8Var4 = xb8Var3.X0;
                if (sb8Var4 != null) {
                    sb8Var4.a();
                    return;
                }
                return;
            case 4:
                xb8 xb8Var4 = sb8Var.x;
                xb8Var4.U0(xb8Var4.f1);
                sb8 sb8Var5 = xb8Var4.X0;
                if (sb8Var5 != null) {
                    sb8Var5.a();
                    return;
                }
                return;
            case 5:
                xb8 xb8Var5 = sb8Var.x;
                xb8Var5.U0(xb8Var5.f1);
                sb8 sb8Var6 = xb8Var5.X0;
                if (sb8Var6 != null) {
                    sb8Var6.a();
                    return;
                }
                return;
            case 6:
                xb8 xb8Var6 = sb8Var.x;
                xb8Var6.G0();
                sb8 sb8Var7 = xb8Var6.X0;
                if (sb8Var7 != null) {
                    sb8Var7.a();
                    return;
                }
                return;
            case 7:
                xb8 xb8Var7 = sb8Var.x;
                pm.g(xb8Var7.s1.b());
                xb8Var7.C0();
                sb8 sb8Var8 = xb8Var7.X0;
                if (sb8Var8 != null) {
                    sb8Var8.a();
                    return;
                }
                return;
            case 8:
                xb8 xb8Var8 = sb8Var.x;
                xb8Var8.N0(false);
                sb8 sb8Var9 = xb8Var8.X0;
                if (sb8Var9 != null) {
                    sb8Var9.a();
                    return;
                }
                return;
            case 9:
                xb8 xb8Var9 = sb8Var.x;
                wb8 wb8Var = xb8Var9.s1;
                wb8Var.a.translated = false;
                e9b e9bVar = gg7.w1(xb8Var9.g2).S1().k;
                e0d e0dVar = wb8Var.a;
                e9bVar.k(e0dVar.dialogId, e0dVar);
                xb8Var9.Z();
                xb8Var9.W0(false);
                sb8 sb8Var10 = xb8Var9.X0;
                if (sb8Var10 != null) {
                    sb8Var10.a();
                    return;
                }
                return;
            case 10:
                xb8 xb8Var10 = sb8Var.x;
                wb8 wb8Var2 = xb8Var10.s1;
                wb8Var2.a.translated = true;
                xb8Var10.Z();
                tb8 tb8Var = xb8Var10.u1;
                if (tb8Var != null) {
                    efb efbVar = ((web) tb8Var).d;
                    efbVar.c1 = true;
                    efbVar.U();
                }
                e9b e9bVar2 = gg7.w1(xb8Var10.g2).S1().k;
                e0d e0dVar2 = wb8Var2.a;
                e9bVar2.k(e0dVar2.dialogId, e0dVar2);
                long currentTimeMillis = System.currentTimeMillis();
                jb8 jb8Var = new jb8(sb8Var, (byte) 0);
                ecf ecfVar = gg7.w1(xb8Var10.g2).o4;
                e0d e0dVar3 = wb8Var2.a;
                uu uuVar = new uu(jb8Var, currentTimeMillis, (byte) 25);
                HashSet hashSet = ecfVar.T;
                if (e0dVar3 != null) {
                    qci qciVar = new qci((byte) 29);
                    String D0 = paf.D0();
                    if (e0dVar3.translatedText != null && TextUtils.equals(e0dVar3.translatedLng, D0)) {
                        uuVar.run();
                    } else if (hashSet.contains(qciVar)) {
                        uuVar.run();
                    } else {
                        hashSet.add(qciVar);
                        age ageVar = new age();
                        ageVar.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = e0dVar3.caption;
                        tL_textWithEntities.entities = e0dVar3.entities;
                        ageVar.text.add(tL_textWithEntities);
                        ageVar.to_lang = ecf.J(D0);
                        ecfVar.getConnectionsManager().sendRequest(ageVar, new bp0(ecfVar, e0dVar3, D0, qciVar, uuVar, tL_textWithEntities, (byte) 7));
                    }
                }
                xb8Var10.W0(false);
                xb8Var10.L2 = true;
                xb8Var10.o0.E(true);
                sb8 sb8Var11 = xb8Var10.X0;
                if (sb8Var11 != null) {
                    sb8Var11.a();
                    return;
                }
                return;
            case 11:
                xb8 xb8Var11 = sb8Var.x;
                xb8Var11.G0();
                sb8 sb8Var12 = xb8Var11.X0;
                if (sb8Var12 != null) {
                    sb8Var12.a();
                    return;
                }
                return;
            case 12:
                xb8 xb8Var12 = sb8Var.x;
                pm.g(xb8Var12.s1.b());
                xb8Var12.C0();
                sb8 sb8Var13 = xb8Var12.X0;
                if (sb8Var13 != null) {
                    sb8Var13.a();
                    return;
                }
                return;
            case 13:
                xb8 xb8Var13 = sb8Var.x;
                xb8Var13.N0(false);
                sb8 sb8Var14 = xb8Var13.X0;
                if (sb8Var14 != null) {
                    sb8Var14.a();
                    return;
                }
                return;
            case 14:
                id6 id6Var = id6.Q;
                if (id6Var != null) {
                    id6Var.H();
                }
                sb8 sb8Var15 = sb8Var.x.X0;
                if (sb8Var15 != null) {
                    sb8Var15.a();
                    return;
                }
                return;
            default:
                sb8Var.x.i3.b();
                return;
        }
    }
}
