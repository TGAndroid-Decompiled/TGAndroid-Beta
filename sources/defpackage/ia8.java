package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
public final class ia8 implements te, e61 {
    public final byte a;
    public final xb8 b;

    public ia8(xb8 xb8Var, byte b) {
        this.a = b;
        this.b = xb8Var;
    }

    @Override
    public final void h(int i) {
        if (i == 0) {
            this.b.D0();
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        lqb lqbVar;
        qnc qncVar;
        t8d t8dVar;
        e0d e0dVar;
        byte b = this.a;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                wb8 wb8Var = xb8Var.s1;
                lqb lqbVar2 = null;
                if (wb8Var.f && (e0dVar = wb8Var.a) != null) {
                    mfc mfcVar = e0dVar.media;
                    if (mfcVar instanceof ngc) {
                        c2c c2cVar = ((ngc) mfcVar).call;
                        id6 id6Var = id6.Q;
                        if (id6Var != null && id6Var.i(c2cVar)) {
                            id6.Q.h();
                            if (id6.Q != null) {
                                id6.Q = null;
                                ws7.f(xb8Var.g2).k(178, Long.valueOf(id6.Q.j()));
                            }
                        }
                    }
                }
                e0d e0dVar2 = wb8Var.a;
                if (e0dVar2 instanceof e8b) {
                    f8b f8bVar = ((e8b) e0dVar2).a;
                    mfc mfcVar2 = e0dVar2.media;
                    f8bVar.getClass();
                    f8bVar.F(new ArrayList(Arrays.asList(mfcVar2)));
                } else if (e0dVar2 != null) {
                    xb8 xb8Var2 = wb8Var.k;
                    t8b t8bVar = xb8Var2.w1;
                    long j = xb8Var2.f1;
                    bm6 bm6Var = t8bVar.i;
                    int i2 = t8bVar.a;
                    if (!(e0dVar2 instanceof g0d)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                lqb lqbVar3 = lqbVar2;
                                lqbVar = lqbVar3;
                                qncVar = (qnc) bm6Var.f(j);
                                t8dVar = lqbVar3;
                            } else if (j >= 0) {
                                t8d c2 = gg7.w1(i2).c2(j);
                                if (c2 != null) {
                                    t8dVar = c2;
                                    qncVar = c2.stories;
                                    lqbVar = lqbVar2;
                                } else {
                                    lqbVar = lqbVar2;
                                    t8dVar = c2;
                                    qncVar = lqbVar;
                                }
                            } else {
                                lqb P0 = gg7.w1(i2).P0(-j);
                                if (P0 != null) {
                                    lqbVar = P0;
                                    qncVar = P0.stories;
                                    t8dVar = lqbVar2;
                                } else {
                                    lqb lqbVar4 = lqbVar2;
                                    lqbVar = P0;
                                    qncVar = lqbVar4;
                                    t8dVar = lqbVar4;
                                }
                            }
                            if (qncVar != null) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < qncVar.stories.size()) {
                                        if (qncVar.stories.get(i4).id == e0dVar2.id) {
                                            qncVar.stories.remove(i4);
                                            if (qncVar.stories.size() == 0) {
                                                if (!t8bVar.L(j)) {
                                                    bm6Var.l(j);
                                                    t8bVar.g.remove(qncVar);
                                                    t8bVar.h.remove(qncVar);
                                                }
                                                if (j > 0) {
                                                    s8d b2 = gg7.w1(i2).b2(Long.valueOf(j));
                                                    if (b2 != null) {
                                                        b2.stories_unavailable = true;
                                                    }
                                                } else {
                                                    iqb O0 = gg7.w1(i2).O0(Long.valueOf(-j));
                                                    if (O0 != null) {
                                                        O0.stories_unavailable = true;
                                                    }
                                                }
                                            }
                                        } else {
                                            i4++;
                                        }
                                    }
                                }
                            }
                            if (lqbVar != null) {
                                wi7.c0(i2).U1(lqbVar, false);
                            }
                            if (t8dVar != 0) {
                                wi7.c0(i2).r2(t8dVar, false);
                            }
                            i3++;
                            lqbVar2 = null;
                        }
                        bme bmeVar = new bme();
                        bmeVar.peer = gg7.w1(i2).n1(j);
                        bmeVar.id.add(Integer.valueOf(e0dVar2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(bmeVar, new y7b(t8bVar, (byte) 3));
                        e9b e9bVar = t8bVar.k;
                        e9bVar.b.a.b(new c9b(e9bVar, j, e0dVar2.id, (byte) 0));
                        ws7.f(i2).k(334, new Object[0]);
                        gg7.w1(i2).B();
                        t8bVar.n0(j, Arrays.asList(e0dVar2));
                    }
                } else {
                    s8b s8bVar = wb8Var.b;
                    if (s8bVar != null) {
                        s8bVar.a();
                    }
                }
                xb8Var.b1();
                if (xb8Var.o1 && xb8Var.e1 == 0) {
                    ((web) xb8Var.u1).j();
                    return;
                }
                int i5 = xb8Var.n1;
                int i6 = xb8Var.e1;
                if (i5 >= i6) {
                    xb8Var.n1 = i6 - 1;
                } else if (i5 < 0) {
                    xb8Var.n1 = 0;
                }
                xb8Var.W0(false);
                efb efbVar = xb8Var.n0;
                if (efbVar != null) {
                    efbVar.m();
                    return;
                }
                return;
            default:
                wa8 wa8Var = xb8Var.F1;
                if (wa8Var != null) {
                    wa8Var.H();
                    return;
                }
                return;
        }
    }
}
