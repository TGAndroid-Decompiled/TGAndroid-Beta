package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class se2 extends sb9 {
    public final Context c;
    public boolean d;
    public final te2 e;

    public se2(te2 te2Var, Context context) {
        this.e = te2Var;
        if (te2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        TLRPC.Chat chat;
        int i = yc9Var.f;
        te2 te2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = te2Var.Q;
        int i2 = te2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = te2Var.O;
        if (!te2Var.x.creator || ((i2 != 0 && (i2 != 2 || !te2Var.L)) || i != 4 || yc9Var.b() != te2Var.f0)) {
            if (te2Var.J) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = yc9Var.b();
                    if (b == te2Var.X) {
                        if (!tL_chatAdminRights.add_admins && ((chat = te2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || te2Var.L) {
                        if (b == te2Var.Y) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !te2Var.F) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == te2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == te2Var.a0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == te2Var.b0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == te2Var.c0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == te2Var.d0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == te2Var.L0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == te2Var.e0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == te2Var.f0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == te2Var.g0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == te2Var.h0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == te2Var.i0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == te2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == te2Var.n0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == te2Var.V0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == te2Var.W0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == te2Var.X0) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == te2Var.o0) {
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
        te2 te2Var = this.e;
        if (te2Var.E == 2) {
            if (i == te2Var.X) {
                return 1L;
            }
            if (i == te2Var.Y) {
                return 2L;
            }
            if (i == te2Var.Z) {
                return 3L;
            }
            if (i == te2Var.c0) {
                return 4L;
            }
            if (i == te2Var.d0) {
                return 5L;
            }
            if (i == te2Var.e0) {
                return 6L;
            }
            if (i == te2Var.f0) {
                return 7L;
            }
            if (i == te2Var.g0) {
                return 8L;
            }
            if (i == te2Var.h0) {
                return 9L;
            }
            if (i == te2Var.i0) {
                return 10L;
            }
            if (i == te2Var.p0) {
                return 11L;
            }
            if (i == te2Var.q0) {
                return 12L;
            }
            if (i == te2Var.r0) {
                return 13L;
            }
            if (i == te2Var.s0) {
                return 14L;
            }
            if (i == te2Var.t0) {
                return 15L;
            }
            if (i == te2Var.u0) {
                return 16L;
            }
            if (i == te2Var.v0) {
                return 17L;
            }
            if (i == te2Var.w0) {
                return 18L;
            }
            if (i == te2Var.x0) {
                return 19L;
            }
            if (i == te2Var.z0) {
                return 20L;
            }
            if (i == te2Var.C0) {
                return 21L;
            }
            if (i == te2Var.I0) {
                return 22L;
            }
            if (i == te2Var.J0) {
                return 23L;
            }
            if (i == te2Var.K0) {
                return 24L;
            }
            if (i == te2Var.L0) {
                return 25L;
            }
            if (i == te2Var.M0) {
                return 26L;
            }
            if (i == te2Var.N0) {
                return 27L;
            }
            if (i == te2Var.y0) {
                return 28L;
            }
            if (i == te2Var.n0) {
                return 29L;
            }
            if (i == te2Var.D0) {
                return 30L;
            }
            if (i == te2Var.F0) {
                return 31L;
            }
            if (i == te2Var.E0) {
                return 32L;
            }
            if (i == te2Var.G0) {
                return 33L;
            }
            if (i == te2Var.H0) {
                return 34L;
            }
            if (i == te2Var.A0) {
                return 35L;
            }
            if (i == te2Var.O0) {
                return 36L;
            }
            if (i == te2Var.Q0) {
                return 37L;
            }
            if (i == te2Var.R0) {
                return 38L;
            }
            if (i == te2Var.S0) {
                return 39L;
            }
            if (i == te2Var.T0) {
                return 40L;
            }
            if (i == te2Var.V0) {
                return 41L;
            }
            if (i == te2Var.W0) {
                return 42L;
            }
            if (i == te2Var.X0) {
                return 43L;
            }
            if (i == te2Var.a0) {
                return 44L;
            }
            if (i == te2Var.j0) {
                return 45L;
            }
            if (i == te2Var.k0) {
                return 46L;
            }
            if (i == te2Var.l0) {
                return 47L;
            }
            if (i == te2Var.m0) {
                return 48L;
            }
            if (i == te2Var.o0) {
                return 49L;
            }
            if (i == te2Var.b0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        te2 te2Var = this.e;
        if (i != te2Var.I0 && i != te2Var.K0 && i != te2Var.J0 && i != te2Var.C0 && i != te2Var.D0 && i != te2Var.F0 && i != te2Var.E0 && i != te2Var.H0 && i != te2Var.G0 && i != te2Var.k0 && i != te2Var.Q0 && i != te2Var.R0 && i != te2Var.S0 && i != te2Var.V0 && i != te2Var.W0 && i != te2Var.X0) {
            if (i != te2Var.A0 && i != te2Var.O0 && i != te2Var.T0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != te2Var.p0 && i != te2Var.r0 && i != te2Var.M0 && i != te2Var.t0) {
                    if (i != 2 && i != te2Var.v0) {
                        if (i != te2Var.Y && i != te2Var.Z && i != te2Var.a0 && i != te2Var.c0 && i != te2Var.d0 && i != te2Var.e0 && i != te2Var.g0 && i != te2Var.h0 && i != te2Var.i0 && i != te2Var.j0 && i != te2Var.z0 && i != te2Var.f0 && i != te2Var.L0 && i != te2Var.X && i != te2Var.n0 && i != te2Var.l0 && i != te2Var.o0 && i != te2Var.b0) {
                            if (i == te2Var.s0 || i == te2Var.x0 || i == te2Var.m0) {
                                return 1;
                            }
                            if (i == te2Var.N0) {
                                return 6;
                            }
                            if (i == te2Var.w0) {
                                return 11;
                            }
                            if (i != te2Var.y0) {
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
    public final void t(defpackage.yc9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se2.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View xfcVar;
        View mi5Var;
        int i2;
        int i3;
        ysb ysbVar;
        Context context = this.c;
        te2 te2Var = this.e;
        switch (i) {
            case 0:
                xfcVar = new xfc(context, null);
                aub.h(ctb.d6, null, xfcVar);
                break;
            case 1:
                xfcVar = new lqb(context);
                break;
            case 2:
            default:
                xfcVar = new trb(context);
                aub.h(ctb.d6, null, xfcVar);
                break;
            case 3:
                mi5Var = new mi5(this.c, ctb.L6, 21, 15, true, null);
                aub.h(ctb.d6, null, mi5Var);
                xfcVar = mi5Var;
                break;
            case 4:
            case 9:
                xfcVar = new ypb(context);
                aub.h(ctb.d6, null, xfcVar);
                break;
            case 5:
                xfcVar = new oha(context, (mm9) null);
                break;
            case 6:
                xfcVar = new fqb(null, context, false);
                aub.h(ctb.d6, null, xfcVar);
                break;
            case 7:
                om8 om8Var = new om8(context, 0, null, null);
                aub.h(ctb.d6, null, om8Var);
                om8Var.c(new b7(this, (byte) 12));
                xfcVar = om8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                te2Var.d = frameLayout;
                int i4 = ctb.a7;
                aub.h(i4, null, frameLayout);
                te2Var.e = new FrameLayout(context);
                hn hnVar = new hn(context, true, false, false);
                te2Var.f = hnVar;
                hnVar.setTypeface(gl.o());
                te2Var.f.setTextColor(-1);
                te2Var.f.setTextSize(gl.M(14.0f));
                te2Var.f.setGravity(17);
                hn hnVar2 = te2Var.f;
                StringBuilder sb = new StringBuilder(ve6.M0(2131754452, null));
                sb.append(" ");
                if (te2Var.L) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(ve6.M0(i2, null));
                hnVar2.setText(sb.toString());
                te2Var.e.addView(te2Var.f, uxe.e(-2, -2, 17));
                te2Var.e.setBackground(usb.f(ctb.Fi, 4.0f));
                te2Var.e.setOnClickListener(new f91(this, (byte) 14));
                te2Var.d.addView(te2Var.e, uxe.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                te2Var.d.setLayoutParams(new kc9(-1, -2));
                View view = new View(context);
                aub.h(i4, null, view);
                te2Var.d.setClipChildren(false);
                te2Var.d.setClipToPadding(false);
                te2Var.d.addView(view, uxe.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                xfcVar = te2Var.d;
                break;
            case 10:
                vh2 vh2Var = new vh2(this.c, 4, 21, false, te2Var.getResourceProvider());
                vh2Var.setPad(1);
                vh2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                vh2Var.getCheckBoxRound().b(ctb.V6, ctb.g7, ctb.k7);
                vh2Var.setEnabled(true);
                aub.h(ctb.d6, null, vh2Var);
                xfcVar = vh2Var;
                break;
            case 11:
                i3 = ((e) te2Var).currentAccount;
                ysbVar = ((e) te2Var).resourceProvider;
                mi5Var = new vob(i3, -te2Var.s, ysbVar, this.c);
                xfcVar = mi5Var;
                break;
        }
        return new yc9(xfcVar);
    }

    @Override
    public final void y(yc9 yc9Var) {
        int b = yc9Var.b();
        te2 te2Var = this.e;
        if (b == te2Var.v0) {
            te2Var.q0(yc9Var.a);
        }
    }

    @Override
    public final void z(yc9 yc9Var) {
        int b = yc9Var.b();
        te2 te2Var = this.e;
        if (b == te2Var.w0 && te2Var.getParentActivity() != null) {
            gl.u1(te2Var.getParentActivity().getCurrentFocus());
        }
    }
}
