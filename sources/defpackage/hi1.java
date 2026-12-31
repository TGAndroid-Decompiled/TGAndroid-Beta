package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class hi1 extends qb9 {
    public final ti1 c;

    public hi1(ti1 ti1Var) {
        this.c = ti1Var;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 5 && i != 6) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.c.V;
    }

    @Override
    public final int d(int i) {
        ti1 ti1Var = this.c;
        if (i == ti1Var.W) {
            return 0;
        }
        if (i == ti1Var.a0) {
            return 2;
        }
        if (i == ti1Var.d0) {
            return 1;
        }
        if (i == ti1Var.X) {
            return 3;
        }
        if (i == ti1Var.f0) {
            return 4;
        }
        if (i != ti1Var.Y && i != ti1Var.g0 && i != ti1Var.j0 && i != ti1Var.l0 && i != ti1Var.n0) {
            if (i != ti1Var.b0 && i != ti1Var.i0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        int i2;
        rzc rzcVar;
        int i3;
        rzc rzcVar2;
        int i4;
        int i5;
        boolean z;
        int i6;
        ti1 ti1Var = this.c;
        long j = ti1Var.a;
        int i7 = rc9Var.f;
        View view = rc9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                hse hseVar = (hse) view;
                                hseVar.setFixedSize(0);
                                if (i == ti1Var.e0) {
                                    hseVar.setFixedSize(12);
                                    hseVar.setText("");
                                    return;
                                } else if (i == ti1Var.Z) {
                                    hseVar.setText(rf6.M0(2131752235, null));
                                    return;
                                } else if (i == ti1Var.c0) {
                                    hseVar.setText(rf6.M0(ti1Var.Z0(), null));
                                    return;
                                } else if (i == ti1Var.h0) {
                                    hseVar.setText(rf6.M0(ti1Var.W0(), null));
                                    return;
                                } else if (i == ti1Var.k0) {
                                    hseVar.setText(rf6.M0(ti1Var.Q0(), null));
                                    return;
                                } else if (i == ti1Var.m0) {
                                    hseVar.setText(rf6.M0(ti1Var.M0(), null));
                                    return;
                                } else if (i == ti1Var.o0) {
                                    hseVar.setText(rf6.M0(ti1Var.X0(), null));
                                    return;
                                } else if (i == 0) {
                                    hseVar.setText("");
                                    hseVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        ii1 ii1Var = (ii1) view;
                        ii1Var.e = false;
                        kpa kpaVar = ii1Var.a;
                        ii1Var.setWillNotDraw(true);
                        if (i == ti1Var.Y) {
                            i6 = ((e) ti1Var).currentAccount;
                            ii1Var.a(i6, ti1Var.f, true);
                            kpaVar.l(rf6.M0(2131752234, null), false);
                            if (ti1Var.b < ti1Var.getMessagesController().r4.n2.f()) {
                                ii1Var.e(ti1Var.getMessagesController().r4.n2.f());
                            } else {
                                ii1Var.e(0);
                            }
                            ii1Var.c(ti1Var.n, false, false);
                            return;
                        } else if (i == ti1Var.g0) {
                            i5 = ((e) ti1Var).currentAccount;
                            ii1Var.a(i5, ti1Var.s, false);
                            kpaVar.l(rf6.M0(2131752248, null), false);
                            if (ti1Var.i0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ii1Var.e = z;
                            ii1Var.setWillNotDraw(!z);
                            if (ti1Var.b < ti1Var.V0()) {
                                ii1Var.e(ti1Var.V0());
                            } else {
                                ii1Var.e(0);
                            }
                            ii1Var.c(ti1Var.x, false, false);
                            return;
                        } else if (i == ti1Var.j0) {
                            i4 = ((e) ti1Var).currentAccount;
                            ii1Var.a(i4, ti1Var.s, false);
                            kpaVar.l(rf6.M0(ti1Var.S0(), null), false);
                            if (ti1Var.b < ti1Var.R0()) {
                                ii1Var.e(ti1Var.R0());
                            } else {
                                ii1Var.e(0);
                            }
                            ii1Var.c(nth.f(ti1Var.H), nth.A(ti1Var.H), false);
                            return;
                        } else if (i == ti1Var.l0) {
                            i3 = ((e) ti1Var).currentAccount;
                            ii1Var.a(i3, ti1Var.s, false);
                            kpaVar.l(rf6.M0(ti1Var.N0(), null), false);
                            if (ti1Var.b < ti1Var.T0()) {
                                ii1Var.e(ti1Var.T0());
                            } else {
                                ii1Var.e(0);
                            }
                            lqb P0 = ti1Var.getMessagesController().P0(-j);
                            if (P0 != null && (rzcVar2 = P0.emojiset) != null) {
                                ii1Var.c(ti1Var.P0(rzcVar2), false, false);
                                return;
                            } else {
                                ii1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == ti1Var.n0) {
                            kpaVar.l(rf6.M0(ti1Var.Y0(), null), false);
                            ii1Var.e(0);
                            lqb P02 = ti1Var.getMessagesController().P0(-j);
                            if (P02 != null && (rzcVar = P02.stickerset) != null) {
                                ii1Var.d(ti1Var.O0(rzcVar));
                                return;
                            } else {
                                ii1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    rre rreVar = (rre) view;
                    if (i == ti1Var.i0) {
                        rreVar.k(rf6.M0(2131752253, null), false);
                        return;
                    }
                    rreVar.k(rf6.M0(ti1Var.b1(), null), false);
                    if (ti1Var.b < ti1Var.L0()) {
                        rreVar.j(ti1Var.L0());
                        return;
                    } else {
                        rreVar.j(0);
                        return;
                    }
                }
                ((r98) view).a(ti1Var.s, false);
                return;
            }
            ((li1) view).a(ti1Var.f, false);
            return;
        }
        ni1 ni1Var = (ni1) view;
        c98 c98Var = ni1Var.a;
        mi1 mi1Var = ni1Var.b;
        i2 = ((e) ti1Var).currentAccount;
        c98Var.b(i2, ti1Var.s, false);
        mi1Var.b(ti1Var.s, false);
        mi1Var.d(ti1Var.x, false, false);
        mi1Var.setForum(ti1Var.d1());
        mi1Var.e(nth.f(ti1Var.H), false, false);
        mi1Var.a(ti1Var.f);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        wue wueVar;
        wue wueVar2;
        wue wueVar3;
        int i2;
        wue wueVar4;
        int i3;
        wue wueVar5;
        ri1 ri1Var;
        wue wueVar6;
        int i4;
        wue wueVar7;
        fo5 fo5Var;
        wue wueVar8;
        int i5;
        ti1 ti1Var = this.c;
        if (i == 0) {
            Activity parentActivity = ti1Var.getParentActivity();
            fo5Var = ((e) ti1Var).parentLayout;
            int U0 = ti1Var.U0();
            long j = ti1Var.a;
            wueVar8 = ((e) ti1Var).resourceProvider;
            pxe pxeVar = new pxe(parentActivity, fo5Var, U0, j, wueVar8);
            pxeVar.L = true;
            pxeVar.setImportantForAccessibility(4);
            pxeVar.y = ti1Var;
            Drawable drawable = ti1Var.L;
            i5 = ((e) ti1Var).currentAccount;
            Drawable e = ur8.e(drawable, i5, ti1Var.J, ti1Var.N);
            ti1Var.L = e;
            pxeVar.setOverrideBackground(e);
            ri1Var = pxeVar;
        } else if (i == 2) {
            Activity parentActivity2 = ti1Var.getParentActivity();
            i4 = ((e) ti1Var).currentAccount;
            wueVar7 = ((e) ti1Var).resourceProvider;
            ri1 ri1Var2 = new ri1(i4, wueVar7, parentActivity2);
            ri1Var2.setWithRemovedStub(true);
            String h = gf2.h(ti1Var.J);
            if (h == null && ti1Var.J == null && ti1Var.K != null) {
                h = "❌";
            }
            ri1Var2.a(h, false);
            ri1Var2.setGalleryWallpaper(ti1Var.K);
            ri1Var2.setOnEmoticonSelected(new yjf(this) {
                public final hi1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    hi1 hi1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            ti1 ti1Var2 = hi1Var.c;
                            if (str == null) {
                                ti1Var2.J = ti1Var2.K;
                            } else if (str.equals("❌")) {
                                ti1Var2.J = null;
                            } else {
                                ?? tLObject = new TLObject();
                                ti1Var2.J = tLObject;
                                tLObject.id = 0L;
                                tLObject.flags |= 4;
                                tLObject.settings = new TLObject();
                                ti1Var2.J.settings.emoticon = str;
                            }
                            ti1Var2.m1(true);
                            ti1Var2.p1(true);
                            return;
                        default:
                            ti1 ti1Var3 = hi1Var.c;
                            ti1Var3.s = ((Integer) obj).intValue();
                            if (ti1Var3.H instanceof twb) {
                                ti1Var3.H = null;
                            }
                            ti1Var3.m1(true);
                            ti1Var3.q1();
                            ti1Var3.o1(true);
                            return;
                    }
                }
            });
            ri1Var = ri1Var2;
        } else if (i == 5) {
            ri1Var = new rre(ti1Var.getParentActivity(), ti1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = ti1Var.getParentActivity();
            wueVar6 = ((e) ti1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = wueVar6;
            kpa kpaVar = new kpa(parentActivity3);
            frameLayout.a = kpaVar;
            kpaVar.setTextSize(16);
            bwe.W(kpaVar, ave.A6, wueVar6);
            frameLayout.addView(kpaVar, g2i.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new cn(pm.M(24.0f), 13, frameLayout, false);
            ri1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = ti1Var.getParentActivity();
            i3 = ((e) ti1Var).currentAccount;
            wueVar5 = ((e) ti1Var).resourceProvider;
            li1 li1Var = new li1(i3, wueVar5, parentActivity4);
            li1Var.b.setOnItemClickListener(new k0(this, li1Var, (byte) 6));
            ri1Var = li1Var;
        } else if (i == 4) {
            Activity parentActivity5 = ti1Var.getParentActivity();
            i2 = ((e) ti1Var).currentAccount;
            wueVar4 = ((e) ti1Var).resourceProvider;
            r98 r98Var = new r98(0, i2, wueVar4, parentActivity5);
            r98Var.setDivider(false);
            r98Var.setOnColorClick(new yjf(this) {
                public final hi1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    hi1 hi1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            ti1 ti1Var2 = hi1Var.c;
                            if (str == null) {
                                ti1Var2.J = ti1Var2.K;
                            } else if (str.equals("❌")) {
                                ti1Var2.J = null;
                            } else {
                                ?? tLObject = new TLObject();
                                ti1Var2.J = tLObject;
                                tLObject.id = 0L;
                                tLObject.flags |= 4;
                                tLObject.settings = new TLObject();
                                ti1Var2.J.settings.emoticon = str;
                            }
                            ti1Var2.m1(true);
                            ti1Var2.p1(true);
                            return;
                        default:
                            ti1 ti1Var3 = hi1Var.c;
                            ti1Var3.s = ((Integer) obj).intValue();
                            if (ti1Var3.H instanceof twb) {
                                ti1Var3.H = null;
                            }
                            ti1Var3.m1(true);
                            ti1Var3.q1();
                            ti1Var3.o1(true);
                            return;
                    }
                }
            });
            ri1Var = r98Var;
        } else if (i == 1) {
            FrameLayout ni1Var = new ni1(ti1Var, ti1Var.getParentActivity());
            ri1Var = ni1Var;
            if (ti1Var.d) {
                ni1Var.setTag(-33024);
                ri1Var = ni1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = ti1Var.getParentActivity();
            wueVar3 = ((e) ti1Var).resourceProvider;
            ri1Var = new xi5(parentActivity6, wueVar3);
        } else if (i == 9) {
            Activity parentActivity7 = ti1Var.getParentActivity();
            wueVar2 = ((e) ti1Var).resourceProvider;
            ri1Var = new e98(wueVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = ti1Var.getParentActivity();
            wueVar = ((e) ti1Var).resourceProvider;
            zm4 zm4Var = new zm4(parentActivity8, wueVar);
            zm4Var.setIsSingleCell(true);
            zm4Var.setViewType(35);
            ri1Var = zm4Var;
        } else {
            ri1Var = new hse(ti1Var.getParentActivity());
        }
        return new rc9(ri1Var);
    }

    @Override
    public final void y(rc9 rc9Var) {
        View view = rc9Var.a;
        boolean z = view instanceof ni1;
        ti1 ti1Var = this.c;
        if (z) {
            mi1 mi1Var = ((ni1) view).b;
            rwb rwbVar = ti1Var.H;
            if (rwbVar instanceof twb) {
                mi1Var.c(wf7.a(rwbVar), false);
                mi1Var.d(((twb) ti1Var.H).pattern_document_id, true, false);
            } else {
                mi1Var.b(ti1Var.s, false);
                mi1Var.d(ti1Var.x, false, false);
            }
            mi1Var.e(nth.f(ti1Var.H), nth.A(ti1Var.H), false);
            mi1Var.setForum(ti1Var.d1());
            mi1Var.a(ti1Var.f);
        } else if (view instanceof pxe) {
            ((pxe) view).setOverrideBackground(ti1Var.L);
        } else {
            ti1.n1(view);
        }
    }
}
