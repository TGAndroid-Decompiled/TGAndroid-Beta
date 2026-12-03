package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gf2 extends lc9 {
    public final Context c;
    public boolean d;
    public final hf2 e;

    public gf2(hf2 hf2Var, Context context) {
        this.e = hf2Var;
        if (hf2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        TLRPC.Chat chat;
        int i = pd9Var.f;
        hf2 hf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = hf2Var.Q;
        int i2 = hf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = hf2Var.O;
        if (!hf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !hf2Var.L)) || i != 4 || pd9Var.b() != hf2Var.f0)) {
            if (hf2Var.J) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = pd9Var.b();
                    if (b == hf2Var.X) {
                        if (!tL_chatAdminRights.add_admins && ((chat = hf2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || hf2Var.L) {
                        if (b == hf2Var.Y) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !hf2Var.F) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == hf2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == hf2Var.a0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == hf2Var.b0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == hf2Var.c0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == hf2Var.d0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == hf2Var.L0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == hf2Var.e0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == hf2Var.f0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == hf2Var.g0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == hf2Var.h0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == hf2Var.i0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == hf2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == hf2Var.n0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == hf2Var.V0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == hf2Var.W0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == hf2Var.X0) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == hf2Var.o0) {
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
        hf2 hf2Var = this.e;
        if (hf2Var.E == 2) {
            if (i == hf2Var.X) {
                return 1L;
            }
            if (i == hf2Var.Y) {
                return 2L;
            }
            if (i == hf2Var.Z) {
                return 3L;
            }
            if (i == hf2Var.c0) {
                return 4L;
            }
            if (i == hf2Var.d0) {
                return 5L;
            }
            if (i == hf2Var.e0) {
                return 6L;
            }
            if (i == hf2Var.f0) {
                return 7L;
            }
            if (i == hf2Var.g0) {
                return 8L;
            }
            if (i == hf2Var.h0) {
                return 9L;
            }
            if (i == hf2Var.i0) {
                return 10L;
            }
            if (i == hf2Var.p0) {
                return 11L;
            }
            if (i == hf2Var.q0) {
                return 12L;
            }
            if (i == hf2Var.r0) {
                return 13L;
            }
            if (i == hf2Var.s0) {
                return 14L;
            }
            if (i == hf2Var.t0) {
                return 15L;
            }
            if (i == hf2Var.u0) {
                return 16L;
            }
            if (i == hf2Var.v0) {
                return 17L;
            }
            if (i == hf2Var.w0) {
                return 18L;
            }
            if (i == hf2Var.x0) {
                return 19L;
            }
            if (i == hf2Var.z0) {
                return 20L;
            }
            if (i == hf2Var.C0) {
                return 21L;
            }
            if (i == hf2Var.I0) {
                return 22L;
            }
            if (i == hf2Var.J0) {
                return 23L;
            }
            if (i == hf2Var.K0) {
                return 24L;
            }
            if (i == hf2Var.L0) {
                return 25L;
            }
            if (i == hf2Var.M0) {
                return 26L;
            }
            if (i == hf2Var.N0) {
                return 27L;
            }
            if (i == hf2Var.y0) {
                return 28L;
            }
            if (i == hf2Var.n0) {
                return 29L;
            }
            if (i == hf2Var.D0) {
                return 30L;
            }
            if (i == hf2Var.F0) {
                return 31L;
            }
            if (i == hf2Var.E0) {
                return 32L;
            }
            if (i == hf2Var.G0) {
                return 33L;
            }
            if (i == hf2Var.H0) {
                return 34L;
            }
            if (i == hf2Var.A0) {
                return 35L;
            }
            if (i == hf2Var.O0) {
                return 36L;
            }
            if (i == hf2Var.Q0) {
                return 37L;
            }
            if (i == hf2Var.R0) {
                return 38L;
            }
            if (i == hf2Var.S0) {
                return 39L;
            }
            if (i == hf2Var.T0) {
                return 40L;
            }
            if (i == hf2Var.V0) {
                return 41L;
            }
            if (i == hf2Var.W0) {
                return 42L;
            }
            if (i == hf2Var.X0) {
                return 43L;
            }
            if (i == hf2Var.a0) {
                return 44L;
            }
            if (i == hf2Var.j0) {
                return 45L;
            }
            if (i == hf2Var.k0) {
                return 46L;
            }
            if (i == hf2Var.l0) {
                return 47L;
            }
            if (i == hf2Var.m0) {
                return 48L;
            }
            if (i == hf2Var.o0) {
                return 49L;
            }
            if (i == hf2Var.b0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        hf2 hf2Var = this.e;
        if (i != hf2Var.I0 && i != hf2Var.K0 && i != hf2Var.J0 && i != hf2Var.C0 && i != hf2Var.D0 && i != hf2Var.F0 && i != hf2Var.E0 && i != hf2Var.H0 && i != hf2Var.G0 && i != hf2Var.k0 && i != hf2Var.Q0 && i != hf2Var.R0 && i != hf2Var.S0 && i != hf2Var.V0 && i != hf2Var.W0 && i != hf2Var.X0) {
            if (i != hf2Var.A0 && i != hf2Var.O0 && i != hf2Var.T0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != hf2Var.p0 && i != hf2Var.r0 && i != hf2Var.M0 && i != hf2Var.t0) {
                    if (i != 2 && i != hf2Var.v0) {
                        if (i != hf2Var.Y && i != hf2Var.Z && i != hf2Var.a0 && i != hf2Var.c0 && i != hf2Var.d0 && i != hf2Var.e0 && i != hf2Var.g0 && i != hf2Var.h0 && i != hf2Var.i0 && i != hf2Var.j0 && i != hf2Var.z0 && i != hf2Var.f0 && i != hf2Var.L0 && i != hf2Var.X && i != hf2Var.n0 && i != hf2Var.l0 && i != hf2Var.o0 && i != hf2Var.b0) {
                            if (i == hf2Var.s0 || i == hf2Var.x0 || i == hf2Var.m0) {
                                return 1;
                            }
                            if (i == hf2Var.N0) {
                                return 6;
                            }
                            if (i == hf2Var.w0) {
                                return 11;
                            }
                            if (i != hf2Var.y0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View ugcVar;
        View hj5Var;
        int i2;
        int i3;
        stb stbVar;
        Context context = this.c;
        hf2 hf2Var = this.e;
        switch (i) {
            case 0:
                ugcVar = new ugc(context, null);
                uub.h(wtb.d6, null, ugcVar);
                break;
            case 1:
                ugcVar = new grb(context);
                break;
            case 2:
            default:
                ugcVar = new osb(context);
                uub.h(wtb.d6, null, ugcVar);
                break;
            case 3:
                hj5Var = new hj5(this.c, wtb.L6, 21, 15, true, null);
                uub.h(wtb.d6, null, hj5Var);
                ugcVar = hj5Var;
                break;
            case 4:
            case 9:
                ugcVar = new tqb(context);
                uub.h(wtb.d6, null, ugcVar);
                break;
            case 5:
                ugcVar = new fia(context, (ep9) null);
                break;
            case 6:
                ugcVar = new arb(null, context, false);
                uub.h(wtb.d6, null, ugcVar);
                break;
            case 7:
                fn8 fn8Var = new fn8(context, 0, null, null);
                uub.h(wtb.d6, null, fn8Var);
                fn8Var.c(new b7(this, (byte) 12));
                ugcVar = fn8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                hf2Var.d = frameLayout;
                int i4 = wtb.a7;
                uub.h(i4, null, frameLayout);
                hf2Var.e = new FrameLayout(context);
                vn vnVar = new vn(context, true, false, false);
                hf2Var.f = vnVar;
                vnVar.setTypeface(pl.o());
                hf2Var.f.setTextColor(-1);
                hf2Var.f.setTextSize(pl.M(14.0f));
                hf2Var.f.setGravity(17);
                vn vnVar2 = hf2Var.f;
                StringBuilder sb = new StringBuilder(qf6.M0(2131754452, null));
                sb.append(" ");
                if (hf2Var.L) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(qf6.M0(i2, null));
                vnVar2.setText(sb.toString());
                hf2Var.e.addView(hf2Var.f, sye.e(-2, -2, 17));
                hf2Var.e.setBackground(otb.f(wtb.Fi, 4.0f));
                hf2Var.e.setOnClickListener(new s91(this, (byte) 14));
                hf2Var.d.addView(hf2Var.e, sye.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                hf2Var.d.setLayoutParams(new bd9(-1, -2));
                View view = new View(context);
                uub.h(i4, null, view);
                hf2Var.d.setClipChildren(false);
                hf2Var.d.setClipToPadding(false);
                hf2Var.d.addView(view, sye.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                ugcVar = hf2Var.d;
                break;
            case 10:
                ji2 ji2Var = new ji2(this.c, 4, 21, false, hf2Var.getResourceProvider());
                ji2Var.setPad(1);
                ji2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ji2Var.getCheckBoxRound().b(wtb.V6, wtb.g7, wtb.k7);
                ji2Var.setEnabled(true);
                uub.h(wtb.d6, null, ji2Var);
                ugcVar = ji2Var;
                break;
            case 11:
                i3 = ((e) hf2Var).currentAccount;
                stbVar = ((e) hf2Var).resourceProvider;
                hj5Var = new ppb(i3, -hf2Var.s, stbVar, this.c);
                ugcVar = hj5Var;
                break;
        }
        return new pd9(ugcVar);
    }

    @Override
    public final void y(pd9 pd9Var) {
        int b = pd9Var.b();
        hf2 hf2Var = this.e;
        if (b == hf2Var.v0) {
            hf2Var.r0(pd9Var.a);
        }
    }

    @Override
    public final void z(pd9 pd9Var) {
        int b = pd9Var.b();
        hf2 hf2Var = this.e;
        if (b == hf2Var.w0 && hf2Var.getParentActivity() != null) {
            pl.v1(hf2Var.getParentActivity().getCurrentFocus());
        }
    }
}
