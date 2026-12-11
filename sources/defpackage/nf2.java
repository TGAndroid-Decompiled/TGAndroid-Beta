package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nf2 extends xe9 {
    public final Context c;
    public boolean d;
    public final of2 e;

    public nf2(of2 of2Var, Context context) {
        this.e = of2Var;
        if (of2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        TLRPC.Chat chat;
        int i = zf9Var.f;
        of2 of2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = of2Var.Q;
        int i2 = of2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = of2Var.O;
        if (!of2Var.x.creator || ((i2 != 0 && (i2 != 2 || !of2Var.L)) || i != 4 || zf9Var.b() != of2Var.f0)) {
            if (of2Var.J) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = zf9Var.b();
                    if (b == of2Var.X) {
                        if (!tL_chatAdminRights.add_admins && ((chat = of2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || of2Var.L) {
                        if (b == of2Var.Y) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !of2Var.F) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == of2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == of2Var.a0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == of2Var.b0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == of2Var.c0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == of2Var.d0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == of2Var.L0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == of2Var.e0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == of2Var.f0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == of2Var.g0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == of2Var.h0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == of2Var.i0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == of2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == of2Var.n0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == of2Var.V0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == of2Var.W0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == of2Var.X0) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == of2Var.o0) {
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
        of2 of2Var = this.e;
        if (of2Var.E == 2) {
            if (i == of2Var.X) {
                return 1L;
            }
            if (i == of2Var.Y) {
                return 2L;
            }
            if (i == of2Var.Z) {
                return 3L;
            }
            if (i == of2Var.c0) {
                return 4L;
            }
            if (i == of2Var.d0) {
                return 5L;
            }
            if (i == of2Var.e0) {
                return 6L;
            }
            if (i == of2Var.f0) {
                return 7L;
            }
            if (i == of2Var.g0) {
                return 8L;
            }
            if (i == of2Var.h0) {
                return 9L;
            }
            if (i == of2Var.i0) {
                return 10L;
            }
            if (i == of2Var.p0) {
                return 11L;
            }
            if (i == of2Var.q0) {
                return 12L;
            }
            if (i == of2Var.r0) {
                return 13L;
            }
            if (i == of2Var.s0) {
                return 14L;
            }
            if (i == of2Var.t0) {
                return 15L;
            }
            if (i == of2Var.u0) {
                return 16L;
            }
            if (i == of2Var.v0) {
                return 17L;
            }
            if (i == of2Var.w0) {
                return 18L;
            }
            if (i == of2Var.x0) {
                return 19L;
            }
            if (i == of2Var.z0) {
                return 20L;
            }
            if (i == of2Var.C0) {
                return 21L;
            }
            if (i == of2Var.I0) {
                return 22L;
            }
            if (i == of2Var.J0) {
                return 23L;
            }
            if (i == of2Var.K0) {
                return 24L;
            }
            if (i == of2Var.L0) {
                return 25L;
            }
            if (i == of2Var.M0) {
                return 26L;
            }
            if (i == of2Var.N0) {
                return 27L;
            }
            if (i == of2Var.y0) {
                return 28L;
            }
            if (i == of2Var.n0) {
                return 29L;
            }
            if (i == of2Var.D0) {
                return 30L;
            }
            if (i == of2Var.F0) {
                return 31L;
            }
            if (i == of2Var.E0) {
                return 32L;
            }
            if (i == of2Var.G0) {
                return 33L;
            }
            if (i == of2Var.H0) {
                return 34L;
            }
            if (i == of2Var.A0) {
                return 35L;
            }
            if (i == of2Var.O0) {
                return 36L;
            }
            if (i == of2Var.Q0) {
                return 37L;
            }
            if (i == of2Var.R0) {
                return 38L;
            }
            if (i == of2Var.S0) {
                return 39L;
            }
            if (i == of2Var.T0) {
                return 40L;
            }
            if (i == of2Var.V0) {
                return 41L;
            }
            if (i == of2Var.W0) {
                return 42L;
            }
            if (i == of2Var.X0) {
                return 43L;
            }
            if (i == of2Var.a0) {
                return 44L;
            }
            if (i == of2Var.j0) {
                return 45L;
            }
            if (i == of2Var.k0) {
                return 46L;
            }
            if (i == of2Var.l0) {
                return 47L;
            }
            if (i == of2Var.m0) {
                return 48L;
            }
            if (i == of2Var.o0) {
                return 49L;
            }
            if (i == of2Var.b0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        of2 of2Var = this.e;
        if (i != of2Var.I0 && i != of2Var.K0 && i != of2Var.J0 && i != of2Var.C0 && i != of2Var.D0 && i != of2Var.F0 && i != of2Var.E0 && i != of2Var.H0 && i != of2Var.G0 && i != of2Var.k0 && i != of2Var.Q0 && i != of2Var.R0 && i != of2Var.S0 && i != of2Var.V0 && i != of2Var.W0 && i != of2Var.X0) {
            if (i != of2Var.A0 && i != of2Var.O0 && i != of2Var.T0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != of2Var.p0 && i != of2Var.r0 && i != of2Var.M0 && i != of2Var.t0) {
                    if (i != 2 && i != of2Var.v0) {
                        if (i != of2Var.Y && i != of2Var.Z && i != of2Var.a0 && i != of2Var.c0 && i != of2Var.d0 && i != of2Var.e0 && i != of2Var.g0 && i != of2Var.h0 && i != of2Var.i0 && i != of2Var.j0 && i != of2Var.z0 && i != of2Var.f0 && i != of2Var.L0 && i != of2Var.X && i != of2Var.n0 && i != of2Var.l0 && i != of2Var.o0 && i != of2Var.b0) {
                            if (i == of2Var.s0 || i == of2Var.x0 || i == of2Var.m0) {
                                return 1;
                            }
                            if (i == of2Var.N0) {
                                return 6;
                            }
                            if (i == of2Var.w0) {
                                return 11;
                            }
                            if (i != of2Var.y0) {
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
    public final void t(defpackage.zf9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf2.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View zicVar;
        View yk5Var;
        int i2;
        int i3;
        ewb ewbVar;
        Context context = this.c;
        of2 of2Var = this.e;
        switch (i) {
            case 0:
                zicVar = new zic(context, null);
                hxb.h(jwb.d6, null, zicVar);
                break;
            case 1:
                zicVar = new rtb(context);
                break;
            case 2:
            default:
                zicVar = new avb(context);
                hxb.h(jwb.d6, null, zicVar);
                break;
            case 3:
                yk5Var = new yk5(this.c, jwb.L6, 21, 15, true, null);
                hxb.h(jwb.d6, null, yk5Var);
                zicVar = yk5Var;
                break;
            case 4:
            case 9:
                zicVar = new etb(context);
                hxb.h(jwb.d6, null, zicVar);
                break;
            case 5:
                zicVar = new mka(context, (gp9) null);
                break;
            case 6:
                zicVar = new ltb(null, context, false);
                hxb.h(jwb.d6, null, zicVar);
                break;
            case 7:
                qp8 qp8Var = new qp8(context, 0, null, null);
                hxb.h(jwb.d6, null, qp8Var);
                qp8Var.c(new d7(this, (byte) 11));
                zicVar = qp8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                of2Var.d = frameLayout;
                int i4 = jwb.a7;
                hxb.h(i4, null, frameLayout);
                of2Var.e = new FrameLayout(context);
                io ioVar = new io(context, true, false, false);
                of2Var.f = ioVar;
                ioVar.setTypeface(am.o());
                of2Var.f.setTextColor(-1);
                of2Var.f.setTextSize(am.M(14.0f));
                of2Var.f.setGravity(17);
                io ioVar2 = of2Var.f;
                StringBuilder sb = new StringBuilder(jh6.M0(2131754452, null));
                sb.append(" ");
                if (of2Var.L) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(jh6.M0(i2, null));
                ioVar2.setText(sb.toString());
                of2Var.e.addView(of2Var.f, b1f.e(-2, -2, 17));
                of2Var.e.setBackground(awb.f(jwb.Di, 4.0f));
                of2Var.e.setOnClickListener(new u81(this, (byte) 15));
                of2Var.d.addView(of2Var.e, b1f.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                of2Var.d.setLayoutParams(new lf9(-1, -2));
                View view = new View(context);
                hxb.h(i4, null, view);
                of2Var.d.setClipChildren(false);
                of2Var.d.setClipToPadding(false);
                of2Var.d.addView(view, b1f.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                zicVar = of2Var.d;
                break;
            case 10:
                ri2 ri2Var = new ri2(this.c, 4, 21, false, of2Var.getResourceProvider());
                ri2Var.setPad(1);
                ri2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ri2Var.getCheckBoxRound().b(jwb.V6, jwb.g7, jwb.k7);
                ri2Var.setEnabled(true);
                hxb.h(jwb.d6, null, ri2Var);
                zicVar = ri2Var;
                break;
            case 11:
                i3 = ((e) of2Var).currentAccount;
                ewbVar = ((e) of2Var).resourceProvider;
                yk5Var = new asb(i3, -of2Var.s, ewbVar, this.c);
                zicVar = yk5Var;
                break;
        }
        return new zf9(zicVar);
    }

    @Override
    public final void y(zf9 zf9Var) {
        int b = zf9Var.b();
        of2 of2Var = this.e;
        if (b == of2Var.v0) {
            of2Var.s0(zf9Var.a);
        }
    }

    @Override
    public final void z(zf9 zf9Var) {
        int b = zf9Var.b();
        of2 of2Var = this.e;
        if (b == of2Var.w0 && of2Var.getParentActivity() != null) {
            am.w1(of2Var.getParentActivity().getCurrentFocus());
        }
    }
}
