package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ai2 extends tn9 {
    public final Context c;
    public boolean d;
    public final bi2 e;

    public ai2(bi2 bi2Var, Context context) {
        this.e = bi2Var;
        if (bi2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        TLRPC.Chat chat;
        int i = vo9Var.f;
        bi2 bi2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = bi2Var.T;
        int i2 = bi2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = bi2Var.R;
        if (!bi2Var.x.creator || ((i2 != 0 && (i2 != 2 || !bi2Var.O)) || i != 4 || vo9Var.b() != bi2Var.i0)) {
            if (bi2Var.M) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = vo9Var.b();
                    if (b == bi2Var.a0) {
                        if (!tL_chatAdminRights.add_admins && ((chat = bi2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || bi2Var.O) {
                        if (b == bi2Var.b0) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !bi2Var.I) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == bi2Var.c0) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == bi2Var.d0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == bi2Var.e0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == bi2Var.f0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == bi2Var.g0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == bi2Var.O0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == bi2Var.h0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == bi2Var.i0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == bi2Var.j0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == bi2Var.k0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == bi2Var.l0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == bi2Var.m0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == bi2Var.q0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == bi2Var.Y0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == bi2Var.Z0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == bi2Var.a1) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == bi2Var.r0) {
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
        return this.e.Z;
    }

    @Override
    public final long c(int i) {
        bi2 bi2Var = this.e;
        if (bi2Var.H == 2) {
            if (i == bi2Var.a0) {
                return 1L;
            }
            if (i == bi2Var.b0) {
                return 2L;
            }
            if (i == bi2Var.c0) {
                return 3L;
            }
            if (i == bi2Var.f0) {
                return 4L;
            }
            if (i == bi2Var.g0) {
                return 5L;
            }
            if (i == bi2Var.h0) {
                return 6L;
            }
            if (i == bi2Var.i0) {
                return 7L;
            }
            if (i == bi2Var.j0) {
                return 8L;
            }
            if (i == bi2Var.k0) {
                return 9L;
            }
            if (i == bi2Var.l0) {
                return 10L;
            }
            if (i == bi2Var.s0) {
                return 11L;
            }
            if (i == bi2Var.t0) {
                return 12L;
            }
            if (i == bi2Var.u0) {
                return 13L;
            }
            if (i == bi2Var.v0) {
                return 14L;
            }
            if (i == bi2Var.w0) {
                return 15L;
            }
            if (i == bi2Var.x0) {
                return 16L;
            }
            if (i == bi2Var.y0) {
                return 17L;
            }
            if (i == bi2Var.z0) {
                return 18L;
            }
            if (i == bi2Var.A0) {
                return 19L;
            }
            if (i == bi2Var.C0) {
                return 20L;
            }
            if (i == bi2Var.F0) {
                return 21L;
            }
            if (i == bi2Var.L0) {
                return 22L;
            }
            if (i == bi2Var.M0) {
                return 23L;
            }
            if (i == bi2Var.N0) {
                return 24L;
            }
            if (i == bi2Var.O0) {
                return 25L;
            }
            if (i == bi2Var.P0) {
                return 26L;
            }
            if (i == bi2Var.Q0) {
                return 27L;
            }
            if (i == bi2Var.B0) {
                return 28L;
            }
            if (i == bi2Var.q0) {
                return 29L;
            }
            if (i == bi2Var.G0) {
                return 30L;
            }
            if (i == bi2Var.I0) {
                return 31L;
            }
            if (i == bi2Var.H0) {
                return 32L;
            }
            if (i == bi2Var.J0) {
                return 33L;
            }
            if (i == bi2Var.K0) {
                return 34L;
            }
            if (i == bi2Var.D0) {
                return 35L;
            }
            if (i == bi2Var.R0) {
                return 36L;
            }
            if (i == bi2Var.T0) {
                return 37L;
            }
            if (i == bi2Var.U0) {
                return 38L;
            }
            if (i == bi2Var.V0) {
                return 39L;
            }
            if (i == bi2Var.W0) {
                return 40L;
            }
            if (i == bi2Var.Y0) {
                return 41L;
            }
            if (i == bi2Var.Z0) {
                return 42L;
            }
            if (i == bi2Var.a1) {
                return 43L;
            }
            if (i == bi2Var.d0) {
                return 44L;
            }
            if (i == bi2Var.m0) {
                return 45L;
            }
            if (i == bi2Var.n0) {
                return 46L;
            }
            if (i == bi2Var.o0) {
                return 47L;
            }
            if (i == bi2Var.p0) {
                return 48L;
            }
            if (i == bi2Var.r0) {
                return 49L;
            }
            if (i == bi2Var.e0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        bi2 bi2Var = this.e;
        if (i != bi2Var.L0 && i != bi2Var.N0 && i != bi2Var.M0 && i != bi2Var.F0 && i != bi2Var.G0 && i != bi2Var.I0 && i != bi2Var.H0 && i != bi2Var.K0 && i != bi2Var.J0 && i != bi2Var.n0 && i != bi2Var.T0 && i != bi2Var.U0 && i != bi2Var.V0 && i != bi2Var.Y0 && i != bi2Var.Z0 && i != bi2Var.a1) {
            if (i != bi2Var.D0 && i != bi2Var.R0 && i != bi2Var.W0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != bi2Var.s0 && i != bi2Var.u0 && i != bi2Var.P0 && i != bi2Var.w0) {
                    if (i != 2 && i != bi2Var.y0) {
                        if (i != bi2Var.b0 && i != bi2Var.c0 && i != bi2Var.d0 && i != bi2Var.f0 && i != bi2Var.g0 && i != bi2Var.h0 && i != bi2Var.j0 && i != bi2Var.k0 && i != bi2Var.l0 && i != bi2Var.m0 && i != bi2Var.C0 && i != bi2Var.i0 && i != bi2Var.O0 && i != bi2Var.a0 && i != bi2Var.q0 && i != bi2Var.o0 && i != bi2Var.r0 && i != bi2Var.e0) {
                            if (i == bi2Var.v0 || i == bi2Var.A0 || i == bi2Var.p0) {
                                return 1;
                            }
                            if (i == bi2Var.Q0) {
                                return 6;
                            }
                            if (i == bi2Var.z0) {
                                return 11;
                            }
                            if (i != bi2Var.B0) {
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
    public final void t(defpackage.vo9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai2.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View uucVar;
        View tr5Var;
        int i2;
        int i3;
        z6c z6cVar;
        Context context = this.c;
        bi2 bi2Var = this.e;
        switch (i) {
            case 0:
                uucVar = new uuc(context, null);
                f8c.h(d7c.X5, null, uucVar);
                break;
            case 1:
                uucVar = new m4c(context);
                break;
            case 2:
            default:
                uucVar = new u5c(context);
                f8c.h(d7c.X5, null, uucVar);
                break;
            case 3:
                tr5Var = new tr5(this.c, d7c.F6, 21, 15, true, null);
                f8c.h(d7c.X5, null, tr5Var);
                uucVar = tr5Var;
                break;
            case 4:
            case 9:
                uucVar = new z3c(context);
                f8c.h(d7c.X5, null, uucVar);
                break;
            case 5:
                uucVar = new qua(context, (hd9) null);
                break;
            case 6:
                uucVar = new g4c(null, context, false);
                f8c.h(d7c.X5, null, uucVar);
                break;
            case 7:
                ay8 ay8Var = new ay8(context, 0, null, null);
                f8c.h(d7c.X5, null, ay8Var);
                ay8Var.d(new d7(this, (byte) 12));
                uucVar = ay8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                bi2Var.d = frameLayout;
                int i4 = d7c.U6;
                f8c.h(i4, null, frameLayout);
                bi2Var.e = new FrameLayout(context);
                kp kpVar = new kp(context, true, false, false);
                bi2Var.f = kpVar;
                kpVar.setTypeface(cn.o());
                bi2Var.f.setTextColor(-1);
                bi2Var.f.setTextSize(cn.M(14.0f));
                bi2Var.f.setGravity(17);
                kp kpVar2 = bi2Var.f;
                StringBuilder sb = new StringBuilder(uo6.M0(2131754452, null));
                sb.append(" ");
                if (bi2Var.O) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(uo6.M0(i2, null));
                kpVar2.setText(sb.toString());
                bi2Var.e.addView(bi2Var.f, eff.e(-2, -2, 17));
                bi2Var.e.setBackground(v6c.f(d7c.xi, 4.0f));
                bi2Var.e.setOnClickListener(new x91(this, (byte) 16));
                bi2Var.d.addView(bi2Var.e, eff.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                bi2Var.d.setLayoutParams(new ho9(-1, -2));
                View view = new View(context);
                f8c.h(i4, null, view);
                bi2Var.d.setClipChildren(false);
                bi2Var.d.setClipToPadding(false);
                bi2Var.d.addView(view, eff.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                uucVar = bi2Var.d;
                break;
            case 10:
                hl2 hl2Var = new hl2(4, 21, bi2Var.getResourceProvider(), this.c, false);
                hl2Var.setPad(1);
                hl2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                hl2Var.getCheckBoxRound().b(d7c.P6, d7c.a7, d7c.e7);
                hl2Var.setEnabled(true);
                f8c.h(d7c.X5, null, hl2Var);
                uucVar = hl2Var;
                break;
            case 11:
                i3 = ((e) bi2Var).currentAccount;
                z6cVar = ((e) bi2Var).resourceProvider;
                tr5Var = new v2c(i3, -bi2Var.s, z6cVar, this.c);
                uucVar = tr5Var;
                break;
        }
        return new vo9(uucVar);
    }

    @Override
    public final void y(vo9 vo9Var) {
        int b = vo9Var.b();
        bi2 bi2Var = this.e;
        if (b == bi2Var.y0) {
            bi2Var.z0(vo9Var.a);
        }
    }

    @Override
    public final void z(vo9 vo9Var) {
        int b = vo9Var.b();
        bi2 bi2Var = this.e;
        if (b == bi2Var.z0 && bi2Var.getParentActivity() != null) {
            cn.x1(bi2Var.getParentActivity().getCurrentFocus());
        }
    }
}
