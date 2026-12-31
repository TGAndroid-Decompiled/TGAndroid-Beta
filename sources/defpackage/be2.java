package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class be2 extends qb9 {
    public final Context c;
    public boolean d;
    public final ce2 e;

    public be2(ce2 ce2Var, Context context) {
        this.e = ce2Var;
        if (ce2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        iqb iqbVar;
        int i = rc9Var.f;
        ce2 ce2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = ce2Var.T;
        int i2 = ce2Var.H;
        jqb jqbVar = ce2Var.R;
        if (!ce2Var.x.creator || ((i2 != 0 && (i2 != 2 || !ce2Var.O)) || i != 4 || rc9Var.b() != ce2Var.i0)) {
            if (ce2Var.M) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = rc9Var.b();
                    if (b == ce2Var.a0) {
                        if (!jqbVar.add_admins && ((iqbVar = ce2Var.x) == null || !iqbVar.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || ce2Var.O) {
                        if (b == ce2Var.b0) {
                            if (jqbVar.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !ce2Var.I) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == ce2Var.c0) {
                            return jqbVar.post_messages;
                        } else {
                            if (b == ce2Var.d0) {
                                return jqbVar.manage_direct_messages;
                            }
                            if (b == ce2Var.e0) {
                                return jqbVar.manage_welcome_messages;
                            }
                            if (b == ce2Var.f0) {
                                return jqbVar.edit_messages;
                            }
                            if (b == ce2Var.g0) {
                                return jqbVar.delete_messages;
                            }
                            if (b == ce2Var.O0) {
                                return jqbVar.manage_call;
                            }
                            if (b == ce2Var.h0) {
                                return jqbVar.add_admins;
                            }
                            if (b == ce2Var.i0) {
                                return jqbVar.anonymous;
                            }
                            if (b == ce2Var.j0) {
                                return jqbVar.ban_users;
                            }
                            if (b == ce2Var.k0) {
                                return jqbVar.invite_users;
                            }
                            if (b == ce2Var.l0) {
                                if (jqbVar.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == ce2Var.m0) {
                                return jqbVar.manage_ranks;
                            } else {
                                if (b == ce2Var.q0) {
                                    return jqbVar.manage_topics;
                                }
                                if (b == ce2Var.Y0) {
                                    return jqbVar.post_stories;
                                }
                                if (b == ce2Var.Z0) {
                                    return jqbVar.edit_stories;
                                }
                                if (b == ce2Var.a1) {
                                    return jqbVar.delete_stories;
                                }
                                if (b == ce2Var.r0) {
                                    return jqbVar.manage_linked_peers;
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
        return this.e.Z;
    }

    @Override
    public final long c(int i) {
        ce2 ce2Var = this.e;
        if (ce2Var.H == 2) {
            if (i == ce2Var.a0) {
                return 1L;
            }
            if (i == ce2Var.b0) {
                return 2L;
            }
            if (i == ce2Var.c0) {
                return 3L;
            }
            if (i == ce2Var.f0) {
                return 4L;
            }
            if (i == ce2Var.g0) {
                return 5L;
            }
            if (i == ce2Var.h0) {
                return 6L;
            }
            if (i == ce2Var.i0) {
                return 7L;
            }
            if (i == ce2Var.j0) {
                return 8L;
            }
            if (i == ce2Var.k0) {
                return 9L;
            }
            if (i == ce2Var.l0) {
                return 10L;
            }
            if (i == ce2Var.s0) {
                return 11L;
            }
            if (i == ce2Var.t0) {
                return 12L;
            }
            if (i == ce2Var.u0) {
                return 13L;
            }
            if (i == ce2Var.v0) {
                return 14L;
            }
            if (i == ce2Var.w0) {
                return 15L;
            }
            if (i == ce2Var.x0) {
                return 16L;
            }
            if (i == ce2Var.y0) {
                return 17L;
            }
            if (i == ce2Var.z0) {
                return 18L;
            }
            if (i == ce2Var.A0) {
                return 19L;
            }
            if (i == ce2Var.C0) {
                return 20L;
            }
            if (i == ce2Var.F0) {
                return 21L;
            }
            if (i == ce2Var.L0) {
                return 22L;
            }
            if (i == ce2Var.M0) {
                return 23L;
            }
            if (i == ce2Var.N0) {
                return 24L;
            }
            if (i == ce2Var.O0) {
                return 25L;
            }
            if (i == ce2Var.P0) {
                return 26L;
            }
            if (i == ce2Var.Q0) {
                return 27L;
            }
            if (i == ce2Var.B0) {
                return 28L;
            }
            if (i == ce2Var.q0) {
                return 29L;
            }
            if (i == ce2Var.G0) {
                return 30L;
            }
            if (i == ce2Var.I0) {
                return 31L;
            }
            if (i == ce2Var.H0) {
                return 32L;
            }
            if (i == ce2Var.J0) {
                return 33L;
            }
            if (i == ce2Var.K0) {
                return 34L;
            }
            if (i == ce2Var.D0) {
                return 35L;
            }
            if (i == ce2Var.R0) {
                return 36L;
            }
            if (i == ce2Var.T0) {
                return 37L;
            }
            if (i == ce2Var.U0) {
                return 38L;
            }
            if (i == ce2Var.V0) {
                return 39L;
            }
            if (i == ce2Var.W0) {
                return 40L;
            }
            if (i == ce2Var.Y0) {
                return 41L;
            }
            if (i == ce2Var.Z0) {
                return 42L;
            }
            if (i == ce2Var.a1) {
                return 43L;
            }
            if (i == ce2Var.d0) {
                return 44L;
            }
            if (i == ce2Var.m0) {
                return 45L;
            }
            if (i == ce2Var.n0) {
                return 46L;
            }
            if (i == ce2Var.o0) {
                return 47L;
            }
            if (i == ce2Var.p0) {
                return 48L;
            }
            if (i == ce2Var.r0) {
                return 49L;
            }
            if (i == ce2Var.e0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        ce2 ce2Var = this.e;
        if (i != ce2Var.L0 && i != ce2Var.N0 && i != ce2Var.M0 && i != ce2Var.F0 && i != ce2Var.G0 && i != ce2Var.I0 && i != ce2Var.H0 && i != ce2Var.K0 && i != ce2Var.J0 && i != ce2Var.n0 && i != ce2Var.T0 && i != ce2Var.U0 && i != ce2Var.V0 && i != ce2Var.Y0 && i != ce2Var.Z0 && i != ce2Var.a1) {
            if (i != ce2Var.D0 && i != ce2Var.R0 && i != ce2Var.W0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != ce2Var.s0 && i != ce2Var.u0 && i != ce2Var.P0 && i != ce2Var.w0) {
                    if (i != 2 && i != ce2Var.y0) {
                        if (i != ce2Var.b0 && i != ce2Var.c0 && i != ce2Var.d0 && i != ce2Var.f0 && i != ce2Var.g0 && i != ce2Var.h0 && i != ce2Var.j0 && i != ce2Var.k0 && i != ce2Var.l0 && i != ce2Var.m0 && i != ce2Var.C0 && i != ce2Var.i0 && i != ce2Var.O0 && i != ce2Var.a0 && i != ce2Var.q0 && i != ce2Var.o0 && i != ce2Var.r0 && i != ce2Var.e0) {
                            if (i == ce2Var.v0 || i == ce2Var.A0 || i == ce2Var.p0) {
                                return 1;
                            }
                            if (i == ce2Var.Q0) {
                                return 6;
                            }
                            if (i == ce2Var.z0) {
                                return 11;
                            }
                            if (i != ce2Var.B0) {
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
    public final void t(defpackage.rc9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be2.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View vhfVar;
        View xi5Var;
        int i2;
        int i3;
        wue wueVar;
        Context context = this.c;
        ce2 ce2Var = this.e;
        switch (i) {
            case 0:
                vhfVar = new vhf(context, null);
                bwe.h(ave.X5, null, vhfVar);
                break;
            case 1:
                vhfVar = new hse(context);
                break;
            case 2:
            default:
                vhfVar = new pte(context);
                bwe.h(ave.X5, null, vhfVar);
                break;
            case 3:
                xi5Var = new xi5(this.c, ave.F6, 21, 15, true, null);
                bwe.h(ave.X5, null, xi5Var);
                vhfVar = xi5Var;
                break;
            case 4:
            case 9:
                vhfVar = new ure(context);
                bwe.h(ave.X5, null, vhfVar);
                break;
            case 5:
                vhfVar = new iga(context, (dd8) null);
                break;
            case 6:
                vhfVar = new bse(null, context, false);
                bwe.h(ave.X5, null, vhfVar);
                break;
            case 7:
                in8 in8Var = new in8(context, 0, null, null);
                bwe.h(ave.X5, null, in8Var);
                in8Var.d(new u(this, (byte) 16));
                vhfVar = in8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                ce2Var.d = frameLayout;
                int i4 = ave.U6;
                bwe.h(i4, null, frameLayout);
                ce2Var.e = new FrameLayout(context);
                xo xoVar = new xo(context, true, false, false);
                ce2Var.f = xoVar;
                xoVar.setTypeface(pm.o());
                ce2Var.f.setTextColor(-1);
                ce2Var.f.setTextSize(pm.M(14.0f));
                ce2Var.f.setGravity(17);
                xo xoVar2 = ce2Var.f;
                StringBuilder sb = new StringBuilder(rf6.M0(2131754452, null));
                sb.append(" ");
                if (ce2Var.O) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(rf6.M0(i2, null));
                xoVar2.setText(sb.toString());
                ce2Var.e.addView(ce2Var.f, g2i.e(-2, -2, 17));
                ce2Var.e.setBackground(sue.f(ave.xi, 4.0f));
                ce2Var.e.setOnClickListener(new d81(this, (byte) 16));
                ce2Var.d.addView(ce2Var.e, g2i.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                ce2Var.d.setLayoutParams(new dc9(-1, -2));
                View view = new View(context);
                bwe.h(i4, null, view);
                ce2Var.d.setClipChildren(false);
                ce2Var.d.setClipToPadding(false);
                ce2Var.d.addView(view, g2i.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                vhfVar = ce2Var.d;
                break;
            case 10:
                bh2 bh2Var = new bh2(4, 21, ce2Var.getResourceProvider(), this.c, false);
                bh2Var.setPad(1);
                bh2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                bh2Var.getCheckBoxRound().b(ave.P6, ave.a7, ave.e7);
                bh2Var.setEnabled(true);
                bwe.h(ave.X5, null, bh2Var);
                vhfVar = bh2Var;
                break;
            case 11:
                i3 = ((e) ce2Var).currentAccount;
                wueVar = ((e) ce2Var).resourceProvider;
                xi5Var = new sqe(i3, -ce2Var.s, wueVar, this.c);
                vhfVar = xi5Var;
                break;
        }
        return new rc9(vhfVar);
    }

    @Override
    public final void y(rc9 rc9Var) {
        int b = rc9Var.b();
        ce2 ce2Var = this.e;
        if (b == ce2Var.y0) {
            ce2Var.y0(rc9Var.a);
        }
    }

    @Override
    public final void z(rc9 rc9Var) {
        int b = rc9Var.b();
        ce2 ce2Var = this.e;
        if (b == ce2Var.z0 && ce2Var.getParentActivity() != null) {
            pm.x1(ce2Var.getParentActivity().getCurrentFocus());
        }
    }
}
