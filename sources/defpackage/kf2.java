package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kf2 extends be9 {
    public final Context c;
    public boolean d;
    public final lf2 e;

    public kf2(lf2 lf2Var, Context context) {
        this.e = lf2Var;
        if (lf2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        TLRPC.Chat chat;
        int i = ef9Var.f;
        lf2 lf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = lf2Var.Q;
        int i2 = lf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = lf2Var.O;
        if (!lf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !lf2Var.L)) || i != 4 || ef9Var.b() != lf2Var.f0)) {
            if (lf2Var.J) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = ef9Var.b();
                    if (b == lf2Var.X) {
                        if (!tL_chatAdminRights.add_admins && ((chat = lf2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || lf2Var.L) {
                        if (b == lf2Var.Y) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !lf2Var.F) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == lf2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == lf2Var.a0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == lf2Var.b0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == lf2Var.c0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == lf2Var.d0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == lf2Var.L0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == lf2Var.e0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == lf2Var.f0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == lf2Var.g0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == lf2Var.h0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == lf2Var.i0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == lf2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == lf2Var.n0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == lf2Var.V0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == lf2Var.W0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == lf2Var.X0) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == lf2Var.o0) {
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
        lf2 lf2Var = this.e;
        if (lf2Var.E == 2) {
            if (i == lf2Var.X) {
                return 1L;
            }
            if (i == lf2Var.Y) {
                return 2L;
            }
            if (i == lf2Var.Z) {
                return 3L;
            }
            if (i == lf2Var.c0) {
                return 4L;
            }
            if (i == lf2Var.d0) {
                return 5L;
            }
            if (i == lf2Var.e0) {
                return 6L;
            }
            if (i == lf2Var.f0) {
                return 7L;
            }
            if (i == lf2Var.g0) {
                return 8L;
            }
            if (i == lf2Var.h0) {
                return 9L;
            }
            if (i == lf2Var.i0) {
                return 10L;
            }
            if (i == lf2Var.p0) {
                return 11L;
            }
            if (i == lf2Var.q0) {
                return 12L;
            }
            if (i == lf2Var.r0) {
                return 13L;
            }
            if (i == lf2Var.s0) {
                return 14L;
            }
            if (i == lf2Var.t0) {
                return 15L;
            }
            if (i == lf2Var.u0) {
                return 16L;
            }
            if (i == lf2Var.v0) {
                return 17L;
            }
            if (i == lf2Var.w0) {
                return 18L;
            }
            if (i == lf2Var.x0) {
                return 19L;
            }
            if (i == lf2Var.z0) {
                return 20L;
            }
            if (i == lf2Var.C0) {
                return 21L;
            }
            if (i == lf2Var.I0) {
                return 22L;
            }
            if (i == lf2Var.J0) {
                return 23L;
            }
            if (i == lf2Var.K0) {
                return 24L;
            }
            if (i == lf2Var.L0) {
                return 25L;
            }
            if (i == lf2Var.M0) {
                return 26L;
            }
            if (i == lf2Var.N0) {
                return 27L;
            }
            if (i == lf2Var.y0) {
                return 28L;
            }
            if (i == lf2Var.n0) {
                return 29L;
            }
            if (i == lf2Var.D0) {
                return 30L;
            }
            if (i == lf2Var.F0) {
                return 31L;
            }
            if (i == lf2Var.E0) {
                return 32L;
            }
            if (i == lf2Var.G0) {
                return 33L;
            }
            if (i == lf2Var.H0) {
                return 34L;
            }
            if (i == lf2Var.A0) {
                return 35L;
            }
            if (i == lf2Var.O0) {
                return 36L;
            }
            if (i == lf2Var.Q0) {
                return 37L;
            }
            if (i == lf2Var.R0) {
                return 38L;
            }
            if (i == lf2Var.S0) {
                return 39L;
            }
            if (i == lf2Var.T0) {
                return 40L;
            }
            if (i == lf2Var.V0) {
                return 41L;
            }
            if (i == lf2Var.W0) {
                return 42L;
            }
            if (i == lf2Var.X0) {
                return 43L;
            }
            if (i == lf2Var.a0) {
                return 44L;
            }
            if (i == lf2Var.j0) {
                return 45L;
            }
            if (i == lf2Var.k0) {
                return 46L;
            }
            if (i == lf2Var.l0) {
                return 47L;
            }
            if (i == lf2Var.m0) {
                return 48L;
            }
            if (i == lf2Var.o0) {
                return 49L;
            }
            if (i == lf2Var.b0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        lf2 lf2Var = this.e;
        if (i != lf2Var.I0 && i != lf2Var.K0 && i != lf2Var.J0 && i != lf2Var.C0 && i != lf2Var.D0 && i != lf2Var.F0 && i != lf2Var.E0 && i != lf2Var.H0 && i != lf2Var.G0 && i != lf2Var.k0 && i != lf2Var.Q0 && i != lf2Var.R0 && i != lf2Var.S0 && i != lf2Var.V0 && i != lf2Var.W0 && i != lf2Var.X0) {
            if (i != lf2Var.A0 && i != lf2Var.O0 && i != lf2Var.T0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != lf2Var.p0 && i != lf2Var.r0 && i != lf2Var.M0 && i != lf2Var.t0) {
                    if (i != 2 && i != lf2Var.v0) {
                        if (i != lf2Var.Y && i != lf2Var.Z && i != lf2Var.a0 && i != lf2Var.c0 && i != lf2Var.d0 && i != lf2Var.e0 && i != lf2Var.g0 && i != lf2Var.h0 && i != lf2Var.i0 && i != lf2Var.j0 && i != lf2Var.z0 && i != lf2Var.f0 && i != lf2Var.L0 && i != lf2Var.X && i != lf2Var.n0 && i != lf2Var.l0 && i != lf2Var.o0 && i != lf2Var.b0) {
                            if (i == lf2Var.s0 || i == lf2Var.x0 || i == lf2Var.m0) {
                                return 1;
                            }
                            if (i == lf2Var.N0) {
                                return 6;
                            }
                            if (i == lf2Var.w0) {
                                return 11;
                            }
                            if (i != lf2Var.y0) {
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
    public final void t(defpackage.ef9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf2.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View qicVar;
        View vj5Var;
        int i2;
        int i3;
        nvb nvbVar;
        Context context = this.c;
        lf2 lf2Var = this.e;
        switch (i) {
            case 0:
                qicVar = new qic(context, null);
                qwb.h(svb.d6, null, qicVar);
                break;
            case 1:
                qicVar = new atb(context);
                break;
            case 2:
            default:
                qicVar = new iub(context);
                qwb.h(svb.d6, null, qicVar);
                break;
            case 3:
                vj5Var = new vj5(this.c, svb.L6, 21, 15, true, null);
                qwb.h(svb.d6, null, vj5Var);
                qicVar = vj5Var;
                break;
            case 4:
            case 9:
                qicVar = new nsb(context);
                qwb.h(svb.d6, null, qicVar);
                break;
            case 5:
                qicVar = new xja(context, (to9) null);
                break;
            case 6:
                qicVar = new usb(null, context, false);
                qwb.h(svb.d6, null, qicVar);
                break;
            case 7:
                to8 to8Var = new to8(context, 0, null, null);
                qwb.h(svb.d6, null, to8Var);
                to8Var.c(new d7(this, (byte) 12));
                qicVar = to8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                lf2Var.d = frameLayout;
                int i4 = svb.a7;
                qwb.h(i4, null, frameLayout);
                lf2Var.e = new FrameLayout(context);
                ao aoVar = new ao(context, true, false, false);
                lf2Var.f = aoVar;
                aoVar.setTypeface(ul.o());
                lf2Var.f.setTextColor(-1);
                lf2Var.f.setTextSize(ul.M(14.0f));
                lf2Var.f.setGravity(17);
                ao aoVar2 = lf2Var.f;
                StringBuilder sb = new StringBuilder(fg6.M0(2131754452, null));
                sb.append(" ");
                if (lf2Var.L) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(fg6.M0(i2, null));
                aoVar2.setText(sb.toString());
                lf2Var.e.addView(lf2Var.f, n0f.e(-2, -2, 17));
                lf2Var.e.setBackground(jvb.f(svb.Di, 4.0f));
                lf2Var.e.setOnClickListener(new x91(this, (byte) 14));
                lf2Var.d.addView(lf2Var.e, n0f.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                lf2Var.d.setLayoutParams(new qe9(-1, -2));
                View view = new View(context);
                qwb.h(i4, null, view);
                lf2Var.d.setClipChildren(false);
                lf2Var.d.setClipToPadding(false);
                lf2Var.d.addView(view, n0f.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                qicVar = lf2Var.d;
                break;
            case 10:
                ni2 ni2Var = new ni2(this.c, 4, 21, false, lf2Var.getResourceProvider());
                ni2Var.setPad(1);
                ni2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ni2Var.getCheckBoxRound().b(svb.V6, svb.g7, svb.k7);
                ni2Var.setEnabled(true);
                qwb.h(svb.d6, null, ni2Var);
                qicVar = ni2Var;
                break;
            case 11:
                i3 = ((e) lf2Var).currentAccount;
                nvbVar = ((e) lf2Var).resourceProvider;
                vj5Var = new jrb(i3, -lf2Var.s, nvbVar, this.c);
                qicVar = vj5Var;
                break;
        }
        return new ef9(qicVar);
    }

    @Override
    public final void y(ef9 ef9Var) {
        int b = ef9Var.b();
        lf2 lf2Var = this.e;
        if (b == lf2Var.v0) {
            lf2Var.r0(ef9Var.a);
        }
    }

    @Override
    public final void z(ef9 ef9Var) {
        int b = ef9Var.b();
        lf2 lf2Var = this.e;
        if (b == lf2Var.w0 && lf2Var.getParentActivity() != null) {
            ul.v1(lf2Var.getParentActivity().getCurrentFocus());
        }
    }
}
