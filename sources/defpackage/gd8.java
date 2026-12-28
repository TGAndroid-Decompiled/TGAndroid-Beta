package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class gd8 implements re, p61 {
    public final byte a;
    public final bf8 b;

    public gd8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override
    public final void h(int i) {
        if (i == 0) {
            this.b.D0();
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        vub vubVar;
        nic nicVar;
        rzc rzcVar;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                af8 af8Var = bf8Var.s1;
                vub vubVar2 = null;
                if (af8Var.f && (storyItem = af8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        h4c h4cVar = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        sg6 sg6Var = sg6.Q;
                        if (sg6Var != null && sg6Var.i(h4cVar)) {
                            sg6.Q.h();
                            if (sg6.Q != null) {
                                sg6.Q = null;
                                yv7.f(bf8Var.g2).k(178, Long.valueOf(sg6.Q.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = af8Var.a;
                if (storyItem2 instanceof odb) {
                    qdb qdbVar = ((odb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    qdbVar.getClass();
                    qdbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    bf8 bf8Var2 = af8Var.k;
                    deb debVar = bf8Var2.w1;
                    long j = bf8Var2.f1;
                    xo6 xo6Var = debVar.i;
                    int i2 = debVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                vub vubVar3 = vubVar2;
                                vubVar = vubVar3;
                                nicVar = (nic) xo6Var.f(j);
                                rzcVar = vubVar3;
                            } else if (j >= 0) {
                                rzc c2 = gj7.w1(i2).c2(j);
                                if (c2 != null) {
                                    rzcVar = c2;
                                    nicVar = c2.stories;
                                    vubVar = vubVar2;
                                } else {
                                    vubVar = vubVar2;
                                    rzcVar = c2;
                                    nicVar = vubVar;
                                }
                            } else {
                                vub P0 = gj7.w1(i2).P0(-j);
                                if (P0 != null) {
                                    vubVar = P0;
                                    nicVar = P0.stories;
                                    rzcVar = vubVar2;
                                } else {
                                    vub vubVar4 = vubVar2;
                                    vubVar = P0;
                                    nicVar = vubVar4;
                                    rzcVar = vubVar4;
                                }
                            }
                            if (nicVar != null) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < nicVar.stories.size()) {
                                        if (nicVar.stories.get(i4).id == storyItem2.id) {
                                            nicVar.stories.remove(i4);
                                            if (nicVar.stories.size() == 0) {
                                                if (!debVar.L(j)) {
                                                    xo6Var.l(j);
                                                    debVar.g.remove(nicVar);
                                                    debVar.h.remove(nicVar);
                                                }
                                                if (j > 0) {
                                                    qzc b2 = gj7.w1(i2).b2(Long.valueOf(j));
                                                    if (b2 != null) {
                                                        b2.stories_unavailable = true;
                                                    }
                                                } else {
                                                    tub O0 = gj7.w1(i2).O0(Long.valueOf(-j));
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
                            if (vubVar != null) {
                                xl7.b0(i2).T1(vubVar, false);
                            }
                            if (rzcVar != 0) {
                                xl7.b0(i2).q2(rzcVar, false);
                            }
                            i3++;
                            vubVar2 = null;
                        }
                        dae daeVar = new dae();
                        daeVar.peer = gj7.w1(i2).n1(j);
                        daeVar.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(daeVar, new hdb(debVar, (byte) 3));
                        peb pebVar = debVar.k;
                        pebVar.b.a.b(new meb(pebVar, j, storyItem2.id, (byte) 0));
                        yv7.f(i2).k(334, new Object[0]);
                        gj7.w1(i2).B();
                        debVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    ceb cebVar = af8Var.b;
                    if (cebVar != null) {
                        cebVar.a();
                    }
                }
                bf8Var.b1();
                if (bf8Var.o1 && bf8Var.e1 == 0) {
                    ((hkb) bf8Var.u1).j();
                    return;
                }
                int i5 = bf8Var.n1;
                int i6 = bf8Var.e1;
                if (i5 >= i6) {
                    bf8Var.n1 = i6 - 1;
                } else if (i5 < 0) {
                    bf8Var.n1 = 0;
                }
                bf8Var.W0(false);
                qkb qkbVar = bf8Var.n0;
                if (qkbVar != null) {
                    qkbVar.n();
                    return;
                }
                return;
            default:
                vd8 vd8Var = bf8Var.F1;
                if (vd8Var != null) {
                    vd8Var.I();
                    return;
                }
                return;
        }
    }
}
