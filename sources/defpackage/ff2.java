package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ff2 extends lc9 {
    public final Context c;
    public boolean d;
    public final gf2 e;

    public ff2(gf2 gf2Var, Context context) {
        this.e = gf2Var;
        if (gf2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        TLRPC.Chat chat;
        int i = pd9Var.f;
        gf2 gf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = gf2Var.Q;
        int i2 = gf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = gf2Var.O;
        if (!gf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !gf2Var.L)) || i != 4 || pd9Var.b() != gf2Var.f0)) {
            if (gf2Var.J) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = pd9Var.b();
                    if (b == gf2Var.X) {
                        if (!tL_chatAdminRights.add_admins && ((chat = gf2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || gf2Var.L) {
                        if (b == gf2Var.Y) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !gf2Var.F) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == gf2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == gf2Var.a0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == gf2Var.b0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == gf2Var.c0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == gf2Var.d0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == gf2Var.L0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == gf2Var.e0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == gf2Var.f0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == gf2Var.g0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == gf2Var.h0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == gf2Var.i0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == gf2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == gf2Var.n0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == gf2Var.V0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == gf2Var.W0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == gf2Var.X0) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == gf2Var.o0) {
                                    return tL_chatAdminRights.manage_linked_peers;
                                }
                            }
                        }
                    } else {
                        return false;
                    }
                }
                if (i == 3 || i == 1 || i == 5 || i == 8 || i == 11) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int b() {
        return this.e.W;
    }

    @Override
    public final long c(int i) {
        gf2 gf2Var = this.e;
        if (gf2Var.E == 2) {
            if (i == gf2Var.X) {
                return 1L;
            }
            if (i == gf2Var.Y) {
                return 2L;
            }
            if (i == gf2Var.Z) {
                return 3L;
            }
            if (i == gf2Var.c0) {
                return 4L;
            }
            if (i == gf2Var.d0) {
                return 5L;
            }
            if (i == gf2Var.e0) {
                return 6L;
            }
            if (i == gf2Var.f0) {
                return 7L;
            }
            if (i == gf2Var.g0) {
                return 8L;
            }
            if (i == gf2Var.h0) {
                return 9L;
            }
            if (i == gf2Var.i0) {
                return 10L;
            }
            if (i == gf2Var.p0) {
                return 11L;
            }
            if (i == gf2Var.q0) {
                return 12L;
            }
            if (i == gf2Var.r0) {
                return 13L;
            }
            if (i == gf2Var.s0) {
                return 14L;
            }
            if (i == gf2Var.t0) {
                return 15L;
            }
            if (i == gf2Var.u0) {
                return 16L;
            }
            if (i == gf2Var.v0) {
                return 17L;
            }
            if (i == gf2Var.w0) {
                return 18L;
            }
            if (i == gf2Var.x0) {
                return 19L;
            }
            if (i == gf2Var.z0) {
                return 20L;
            }
            if (i == gf2Var.C0) {
                return 21L;
            }
            if (i == gf2Var.I0) {
                return 22L;
            }
            if (i == gf2Var.J0) {
                return 23L;
            }
            if (i == gf2Var.K0) {
                return 24L;
            }
            if (i == gf2Var.L0) {
                return 25L;
            }
            if (i == gf2Var.M0) {
                return 26L;
            }
            if (i == gf2Var.N0) {
                return 27L;
            }
            if (i == gf2Var.y0) {
                return 28L;
            }
            if (i == gf2Var.n0) {
                return 29L;
            }
            if (i == gf2Var.D0) {
                return 30L;
            }
            if (i == gf2Var.F0) {
                return 31L;
            }
            if (i == gf2Var.E0) {
                return 32L;
            }
            if (i == gf2Var.G0) {
                return 33L;
            }
            if (i == gf2Var.H0) {
                return 34L;
            }
            if (i == gf2Var.A0) {
                return 35L;
            }
            if (i == gf2Var.O0) {
                return 36L;
            }
            if (i == gf2Var.Q0) {
                return 37L;
            }
            if (i == gf2Var.R0) {
                return 38L;
            }
            if (i == gf2Var.S0) {
                return 39L;
            }
            if (i == gf2Var.T0) {
                return 40L;
            }
            if (i == gf2Var.V0) {
                return 41L;
            }
            if (i == gf2Var.W0) {
                return 42L;
            }
            if (i == gf2Var.X0) {
                return 43L;
            }
            if (i == gf2Var.a0) {
                return 44L;
            }
            if (i == gf2Var.j0) {
                return 45L;
            }
            if (i == gf2Var.k0) {
                return 46L;
            }
            if (i == gf2Var.l0) {
                return 47L;
            }
            if (i == gf2Var.m0) {
                return 48L;
            }
            if (i == gf2Var.o0) {
                return 49L;
            }
            if (i == gf2Var.b0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        gf2 gf2Var = this.e;
        if (i != gf2Var.I0 && i != gf2Var.K0 && i != gf2Var.J0 && i != gf2Var.C0 && i != gf2Var.D0 && i != gf2Var.F0 && i != gf2Var.E0 && i != gf2Var.H0 && i != gf2Var.G0 && i != gf2Var.k0 && i != gf2Var.Q0 && i != gf2Var.R0 && i != gf2Var.S0 && i != gf2Var.V0 && i != gf2Var.W0 && i != gf2Var.X0) {
            if (i != gf2Var.A0 && i != gf2Var.O0 && i != gf2Var.T0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != gf2Var.p0 && i != gf2Var.r0 && i != gf2Var.M0 && i != gf2Var.t0) {
                    if (i != 2 && i != gf2Var.v0) {
                        if (i != gf2Var.Y && i != gf2Var.Z && i != gf2Var.a0 && i != gf2Var.c0 && i != gf2Var.d0 && i != gf2Var.e0 && i != gf2Var.g0 && i != gf2Var.h0 && i != gf2Var.i0 && i != gf2Var.j0 && i != gf2Var.z0 && i != gf2Var.f0 && i != gf2Var.L0 && i != gf2Var.X && i != gf2Var.n0 && i != gf2Var.l0 && i != gf2Var.o0 && i != gf2Var.b0) {
                            if (i == gf2Var.s0 || i == gf2Var.x0 || i == gf2Var.m0) {
                                return 1;
                            }
                            if (i == gf2Var.N0) {
                                return 6;
                            }
                            if (i == gf2Var.w0) {
                                return 11;
                            }
                            if (i != gf2Var.y0) {
                                return 2;
                            }
                            return 8;
                        }
                        return 4;
                    }
                    return 3;
                }
                return 5;
            }
            return 9;
        }
        return 10;
    }

    @Override
    public final void t(defpackage.pd9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff2.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View ugcVar;
        View gj5Var;
        int i2;
        int i3;
        stb stbVar;
        Context context = this.c;
        gf2 gf2Var = this.e;
        switch (i) {
            case 0:
                ugcVar = new ugc(context, null);
                vub.h(xtb.d6, null, ugcVar);
                break;
            case 1:
                ugcVar = new grb(context);
                break;
            case 2:
            default:
                ugcVar = new osb(context);
                vub.h(xtb.d6, null, ugcVar);
                break;
            case 3:
                gj5Var = new gj5(this.c, xtb.L6, 21, 15, true, null);
                vub.h(xtb.d6, null, gj5Var);
                ugcVar = gj5Var;
                break;
            case 4:
            case 9:
                ugcVar = new tqb(context);
                vub.h(xtb.d6, null, ugcVar);
                break;
            case 5:
                ugcVar = new fia(context, (dn9) null);
                break;
            case 6:
                ugcVar = new arb(null, context, false);
                vub.h(xtb.d6, null, ugcVar);
                break;
            case 7:
                fn8 fn8Var = new fn8(context, 0, null, null);
                vub.h(xtb.d6, null, fn8Var);
                fn8Var.c(new b7(this, (byte) 12));
                ugcVar = fn8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                gf2Var.d = frameLayout;
                int i4 = xtb.a7;
                vub.h(i4, null, frameLayout);
                gf2Var.e = new FrameLayout(context);
                un unVar = new un(context, true, false, false);
                gf2Var.f = unVar;
                unVar.setTypeface(ol.o());
                gf2Var.f.setTextColor(-1);
                gf2Var.f.setTextSize(ol.M(14.0f));
                gf2Var.f.setGravity(17);
                un unVar2 = gf2Var.f;
                StringBuilder sb = new StringBuilder(pf6.M0(2131754452, null));
                sb.append(" ");
                if (gf2Var.L) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(pf6.M0(i2, null));
                unVar2.setText(sb.toString());
                gf2Var.e.addView(gf2Var.f, tye.e(-2, -2, 17));
                gf2Var.e.setBackground(otb.f(xtb.Fi, 4.0f));
                gf2Var.e.setOnClickListener(new r91(this, (byte) 14));
                gf2Var.d.addView(gf2Var.e, tye.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                gf2Var.d.setLayoutParams(new bd9(-1, -2));
                View view = new View(context);
                vub.h(i4, null, view);
                gf2Var.d.setClipChildren(false);
                gf2Var.d.setClipToPadding(false);
                gf2Var.d.addView(view, tye.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                ugcVar = gf2Var.d;
                break;
            case 10:
                ii2 ii2Var = new ii2(this.c, 4, 21, false, gf2Var.getResourceProvider());
                ii2Var.setPad(1);
                ii2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ii2Var.getCheckBoxRound().b(xtb.V6, xtb.g7, xtb.k7);
                ii2Var.setEnabled(true);
                vub.h(xtb.d6, null, ii2Var);
                ugcVar = ii2Var;
                break;
            case 11:
                i3 = ((e) gf2Var).currentAccount;
                stbVar = ((e) gf2Var).resourceProvider;
                gj5Var = new ppb(i3, -gf2Var.s, stbVar, this.c);
                ugcVar = gj5Var;
                break;
        }
        return new pd9(ugcVar);
    }

    @Override
    public final void y(pd9 pd9Var) {
        int b = pd9Var.b();
        gf2 gf2Var = this.e;
        if (b == gf2Var.v0) {
            gf2Var.r0(pd9Var.a);
        }
    }

    @Override
    public final void z(pd9 pd9Var) {
        int b = pd9Var.b();
        gf2 gf2Var = this.e;
        if (b == gf2Var.w0 && gf2Var.getParentActivity() != null) {
            ol.u1(gf2Var.getParentActivity().getCurrentFocus());
        }
    }
}
