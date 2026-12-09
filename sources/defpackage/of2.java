package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class of2 extends gf9 {
    public final Context c;
    public boolean d;
    public final pf2 e;

    public of2(pf2 pf2Var, Context context) {
        this.e = pf2Var;
        if (pf2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        TLRPC.Chat chat;
        int i = ig9Var.f;
        pf2 pf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = pf2Var.Q;
        int i2 = pf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = pf2Var.O;
        if (!pf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !pf2Var.L)) || i != 4 || ig9Var.b() != pf2Var.f0)) {
            if (pf2Var.J) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = ig9Var.b();
                    if (b == pf2Var.X) {
                        if (!tL_chatAdminRights.add_admins && ((chat = pf2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || pf2Var.L) {
                        if (b == pf2Var.Y) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !pf2Var.F) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == pf2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == pf2Var.a0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == pf2Var.b0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == pf2Var.c0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == pf2Var.d0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == pf2Var.L0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == pf2Var.e0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == pf2Var.f0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == pf2Var.g0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == pf2Var.h0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == pf2Var.i0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == pf2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == pf2Var.n0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == pf2Var.V0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == pf2Var.W0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == pf2Var.X0) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == pf2Var.o0) {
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
        pf2 pf2Var = this.e;
        if (pf2Var.E == 2) {
            if (i == pf2Var.X) {
                return 1L;
            }
            if (i == pf2Var.Y) {
                return 2L;
            }
            if (i == pf2Var.Z) {
                return 3L;
            }
            if (i == pf2Var.c0) {
                return 4L;
            }
            if (i == pf2Var.d0) {
                return 5L;
            }
            if (i == pf2Var.e0) {
                return 6L;
            }
            if (i == pf2Var.f0) {
                return 7L;
            }
            if (i == pf2Var.g0) {
                return 8L;
            }
            if (i == pf2Var.h0) {
                return 9L;
            }
            if (i == pf2Var.i0) {
                return 10L;
            }
            if (i == pf2Var.p0) {
                return 11L;
            }
            if (i == pf2Var.q0) {
                return 12L;
            }
            if (i == pf2Var.r0) {
                return 13L;
            }
            if (i == pf2Var.s0) {
                return 14L;
            }
            if (i == pf2Var.t0) {
                return 15L;
            }
            if (i == pf2Var.u0) {
                return 16L;
            }
            if (i == pf2Var.v0) {
                return 17L;
            }
            if (i == pf2Var.w0) {
                return 18L;
            }
            if (i == pf2Var.x0) {
                return 19L;
            }
            if (i == pf2Var.z0) {
                return 20L;
            }
            if (i == pf2Var.C0) {
                return 21L;
            }
            if (i == pf2Var.I0) {
                return 22L;
            }
            if (i == pf2Var.J0) {
                return 23L;
            }
            if (i == pf2Var.K0) {
                return 24L;
            }
            if (i == pf2Var.L0) {
                return 25L;
            }
            if (i == pf2Var.M0) {
                return 26L;
            }
            if (i == pf2Var.N0) {
                return 27L;
            }
            if (i == pf2Var.y0) {
                return 28L;
            }
            if (i == pf2Var.n0) {
                return 29L;
            }
            if (i == pf2Var.D0) {
                return 30L;
            }
            if (i == pf2Var.F0) {
                return 31L;
            }
            if (i == pf2Var.E0) {
                return 32L;
            }
            if (i == pf2Var.G0) {
                return 33L;
            }
            if (i == pf2Var.H0) {
                return 34L;
            }
            if (i == pf2Var.A0) {
                return 35L;
            }
            if (i == pf2Var.O0) {
                return 36L;
            }
            if (i == pf2Var.Q0) {
                return 37L;
            }
            if (i == pf2Var.R0) {
                return 38L;
            }
            if (i == pf2Var.S0) {
                return 39L;
            }
            if (i == pf2Var.T0) {
                return 40L;
            }
            if (i == pf2Var.V0) {
                return 41L;
            }
            if (i == pf2Var.W0) {
                return 42L;
            }
            if (i == pf2Var.X0) {
                return 43L;
            }
            if (i == pf2Var.a0) {
                return 44L;
            }
            if (i == pf2Var.j0) {
                return 45L;
            }
            if (i == pf2Var.k0) {
                return 46L;
            }
            if (i == pf2Var.l0) {
                return 47L;
            }
            if (i == pf2Var.m0) {
                return 48L;
            }
            if (i == pf2Var.o0) {
                return 49L;
            }
            if (i == pf2Var.b0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        pf2 pf2Var = this.e;
        if (i != pf2Var.I0 && i != pf2Var.K0 && i != pf2Var.J0 && i != pf2Var.C0 && i != pf2Var.D0 && i != pf2Var.F0 && i != pf2Var.E0 && i != pf2Var.H0 && i != pf2Var.G0 && i != pf2Var.k0 && i != pf2Var.Q0 && i != pf2Var.R0 && i != pf2Var.S0 && i != pf2Var.V0 && i != pf2Var.W0 && i != pf2Var.X0) {
            if (i != pf2Var.A0 && i != pf2Var.O0 && i != pf2Var.T0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != pf2Var.p0 && i != pf2Var.r0 && i != pf2Var.M0 && i != pf2Var.t0) {
                    if (i != 2 && i != pf2Var.v0) {
                        if (i != pf2Var.Y && i != pf2Var.Z && i != pf2Var.a0 && i != pf2Var.c0 && i != pf2Var.d0 && i != pf2Var.e0 && i != pf2Var.g0 && i != pf2Var.h0 && i != pf2Var.i0 && i != pf2Var.j0 && i != pf2Var.z0 && i != pf2Var.f0 && i != pf2Var.L0 && i != pf2Var.X && i != pf2Var.n0 && i != pf2Var.l0 && i != pf2Var.o0 && i != pf2Var.b0) {
                            if (i == pf2Var.s0 || i == pf2Var.x0 || i == pf2Var.m0) {
                                return 1;
                            }
                            if (i == pf2Var.N0) {
                                return 6;
                            }
                            if (i == pf2Var.w0) {
                                return 11;
                            }
                            if (i != pf2Var.y0) {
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
    public final void t(defpackage.ig9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of2.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View jjcVar;
        View zk5Var;
        int i2;
        int i3;
        iwb iwbVar;
        Context context = this.c;
        pf2 pf2Var = this.e;
        switch (i) {
            case 0:
                jjcVar = new jjc(context, null);
                lxb.h(nwb.d6, null, jjcVar);
                break;
            case 1:
                jjcVar = new wtb(context);
                break;
            case 2:
            default:
                jjcVar = new evb(context);
                lxb.h(nwb.d6, null, jjcVar);
                break;
            case 3:
                zk5Var = new zk5(this.c, nwb.L6, 21, 15, true, null);
                lxb.h(nwb.d6, null, zk5Var);
                jjcVar = zk5Var;
                break;
            case 4:
            case 9:
                jjcVar = new jtb(context);
                lxb.h(nwb.d6, null, jjcVar);
                break;
            case 5:
                jjcVar = new ska(context, (op9) null);
                break;
            case 6:
                jjcVar = new qtb(null, context, false);
                lxb.h(nwb.d6, null, jjcVar);
                break;
            case 7:
                aq8 aq8Var = new aq8(context, 0, null, null);
                lxb.h(nwb.d6, null, aq8Var);
                aq8Var.c(new d7(this, (byte) 12));
                jjcVar = aq8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                pf2Var.d = frameLayout;
                int i4 = nwb.a7;
                lxb.h(i4, null, frameLayout);
                pf2Var.e = new FrameLayout(context);
                io ioVar = new io(context, true, false, false);
                pf2Var.f = ioVar;
                ioVar.setTypeface(bm.o());
                pf2Var.f.setTextColor(-1);
                pf2Var.f.setTextSize(bm.M(14.0f));
                pf2Var.f.setGravity(17);
                io ioVar2 = pf2Var.f;
                StringBuilder sb = new StringBuilder(kh6.M0(2131754452, null));
                sb.append(" ");
                if (pf2Var.L) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(kh6.M0(i2, null));
                ioVar2.setText(sb.toString());
                pf2Var.e.addView(pf2Var.f, k1f.e(-2, -2, 17));
                pf2Var.e.setBackground(ewb.f(nwb.Di, 4.0f));
                pf2Var.e.setOnClickListener(new u81(this, (byte) 15));
                pf2Var.d.addView(pf2Var.e, k1f.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                pf2Var.d.setLayoutParams(new uf9(-1, -2));
                View view = new View(context);
                lxb.h(i4, null, view);
                pf2Var.d.setClipChildren(false);
                pf2Var.d.setClipToPadding(false);
                pf2Var.d.addView(view, k1f.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                jjcVar = pf2Var.d;
                break;
            case 10:
                ri2 ri2Var = new ri2(this.c, 4, 21, false, pf2Var.getResourceProvider());
                ri2Var.setPad(1);
                ri2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ri2Var.getCheckBoxRound().b(nwb.V6, nwb.g7, nwb.k7);
                ri2Var.setEnabled(true);
                lxb.h(nwb.d6, null, ri2Var);
                jjcVar = ri2Var;
                break;
            case 11:
                i3 = ((e) pf2Var).currentAccount;
                iwbVar = ((e) pf2Var).resourceProvider;
                zk5Var = new esb(i3, -pf2Var.s, iwbVar, this.c);
                jjcVar = zk5Var;
                break;
        }
        return new ig9(jjcVar);
    }

    @Override
    public final void y(ig9 ig9Var) {
        int b = ig9Var.b();
        pf2 pf2Var = this.e;
        if (b == pf2Var.v0) {
            pf2Var.r0(ig9Var.a);
        }
    }

    @Override
    public final void z(ig9 ig9Var) {
        int b = ig9Var.b();
        pf2 pf2Var = this.e;
        if (b == pf2Var.w0 && pf2Var.getParentActivity() != null) {
            bm.w1(pf2Var.getParentActivity().getCurrentFocus());
        }
    }
}
