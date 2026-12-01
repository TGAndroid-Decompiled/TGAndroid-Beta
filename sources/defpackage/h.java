package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_aicompose;
public final class h implements phc {
    public final byte a;
    public final b1 b;

    public h(b1 b1Var, byte b) {
        this.a = b;
        this.b = b1Var;
    }

    @Override
    public final void a(Object obj) {
        int f;
        byte b = this.a;
        int i = 0;
        b1 b1Var = this.b;
        switch (b) {
            case 0:
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj;
                a1 a1Var = b1Var.q2;
                kj5 kj5Var = b1Var.u2;
                if (kj5Var != null) {
                    kj5Var.f(true);
                }
                if (aiComposeTone instanceof u0) {
                    a1Var.d(aiComposeTone, true);
                    b1Var.M2.O(true);
                    gl.e3(new a(b1Var, (byte) 3), 150L);
                    return;
                } else if (aiComposeTone == null) {
                    ArrayList arrayList = b1Var.n2.b;
                    int i2 = 0;
                    while (i < arrayList.size()) {
                        if (arrayList.get(i) instanceof TL_aicompose.TL_aiComposeTone) {
                            i2++;
                        }
                        i++;
                    }
                    int i3 = i2 + 1;
                    boolean p = yfc.h(b1Var.a).p();
                    int i4 = b1Var.a;
                    if (p) {
                        f = fg7.s1(i4).l4.e0.f();
                    } else {
                        f = fg7.s1(i4).l4.d0.f();
                    }
                    if (i3 > f) {
                        b1.m1(new p31(b1Var.z2, b1Var.H0), b1Var.a);
                        return;
                    }
                    s0 s0Var = new s0(b1Var.getContext(), b1Var.H0);
                    s0Var.b2 = new h(b1Var, (byte) 1);
                    s0Var.show();
                    return;
                } else if (a1Var.getSelectedTone() == aiComposeTone) {
                    if (b1Var.T2 || b1Var.T1) {
                        b1Var.V0();
                    }
                    a1Var.c(-1, true);
                    b1Var.T1 = false;
                    b1Var.U1 = null;
                    b1Var.V1 = null;
                    b1Var.U2[1] = null;
                    if (b1Var.c1() && ec.b(b1Var.a, b1Var.c2) != null) {
                        ec.e(b1Var.a, b1Var.c2, null);
                        uw1 uw1Var = b1Var.P2;
                        if (uw1Var != null) {
                            uw1Var.run();
                        }
                    }
                    b1Var.o1(true);
                    b1Var.g1();
                    b1Var.M2.O(true);
                    return;
                } else {
                    a1Var.d(aiComposeTone, true);
                    b1Var.g1();
                    b1Var.M2.O(true);
                    return;
                }
            case 1:
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) obj;
                b1Var.n2.b.add(0, aiComposeTone2);
                b1Var.q1();
                new p31(b1Var.z2, b1Var.H0).p(aiComposeTone2.emoji_id, ue6.a0(null, null, 2131754953, aiComposeTone2.title), ue6.M0(2131754954, null)).j();
                return;
            case 2:
                TL_aicompose.AiComposeTone aiComposeTone3 = (TL_aicompose.AiComposeTone) obj;
                if (aiComposeTone3 instanceof TL_aicompose.TL_aiComposeTone) {
                    ic icVar = b1Var.n2;
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone3;
                    ArrayList arrayList2 = icVar.b;
                    while (true) {
                        if (i < arrayList2.size()) {
                            if ((arrayList2.get(i) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList2.get(i)).id == tL_aiComposeTone.id) {
                                arrayList2.set(i, tL_aiComposeTone);
                                icVar.c();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                b1Var.q1();
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                a1 a1Var2 = b1Var.p2;
                if (a1Var2.getSelectedTab() != intValue) {
                    kj5 kj5Var2 = b1Var.u2;
                    if (kj5Var2 != null) {
                        kj5Var2.f(true);
                    }
                    a1Var2.c(intValue, true);
                    b1Var.g1();
                    b1Var.M2.O(true);
                    return;
                }
                return;
        }
    }
}
