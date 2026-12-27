package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class th2 extends no9 {
    public final Context c;
    public boolean d;
    public final uh2 e;

    public th2(uh2 uh2Var, Context context) {
        this.e = uh2Var;
        if (uh2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        TLRPC.Chat chat;
        int i = pp9Var.f;
        uh2 uh2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = uh2Var.T;
        int i2 = uh2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = uh2Var.R;
        if (!uh2Var.x.creator || ((i2 != 0 && (i2 != 2 || !uh2Var.O)) || i != 4 || pp9Var.b() != uh2Var.i0)) {
            if (uh2Var.M) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = pp9Var.b();
                    if (b == uh2Var.a0) {
                        if (!tL_chatAdminRights.add_admins && ((chat = uh2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || uh2Var.O) {
                        if (b == uh2Var.b0) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !uh2Var.I) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == uh2Var.c0) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == uh2Var.d0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == uh2Var.e0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == uh2Var.f0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == uh2Var.g0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == uh2Var.O0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == uh2Var.h0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == uh2Var.i0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == uh2Var.j0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == uh2Var.k0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == uh2Var.l0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == uh2Var.m0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == uh2Var.q0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == uh2Var.Y0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == uh2Var.Z0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == uh2Var.a1) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == uh2Var.r0) {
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
        uh2 uh2Var = this.e;
        if (uh2Var.H == 2) {
            if (i == uh2Var.a0) {
                return 1L;
            }
            if (i == uh2Var.b0) {
                return 2L;
            }
            if (i == uh2Var.c0) {
                return 3L;
            }
            if (i == uh2Var.f0) {
                return 4L;
            }
            if (i == uh2Var.g0) {
                return 5L;
            }
            if (i == uh2Var.h0) {
                return 6L;
            }
            if (i == uh2Var.i0) {
                return 7L;
            }
            if (i == uh2Var.j0) {
                return 8L;
            }
            if (i == uh2Var.k0) {
                return 9L;
            }
            if (i == uh2Var.l0) {
                return 10L;
            }
            if (i == uh2Var.s0) {
                return 11L;
            }
            if (i == uh2Var.t0) {
                return 12L;
            }
            if (i == uh2Var.u0) {
                return 13L;
            }
            if (i == uh2Var.v0) {
                return 14L;
            }
            if (i == uh2Var.w0) {
                return 15L;
            }
            if (i == uh2Var.x0) {
                return 16L;
            }
            if (i == uh2Var.y0) {
                return 17L;
            }
            if (i == uh2Var.z0) {
                return 18L;
            }
            if (i == uh2Var.A0) {
                return 19L;
            }
            if (i == uh2Var.C0) {
                return 20L;
            }
            if (i == uh2Var.F0) {
                return 21L;
            }
            if (i == uh2Var.L0) {
                return 22L;
            }
            if (i == uh2Var.M0) {
                return 23L;
            }
            if (i == uh2Var.N0) {
                return 24L;
            }
            if (i == uh2Var.O0) {
                return 25L;
            }
            if (i == uh2Var.P0) {
                return 26L;
            }
            if (i == uh2Var.Q0) {
                return 27L;
            }
            if (i == uh2Var.B0) {
                return 28L;
            }
            if (i == uh2Var.q0) {
                return 29L;
            }
            if (i == uh2Var.G0) {
                return 30L;
            }
            if (i == uh2Var.I0) {
                return 31L;
            }
            if (i == uh2Var.H0) {
                return 32L;
            }
            if (i == uh2Var.J0) {
                return 33L;
            }
            if (i == uh2Var.K0) {
                return 34L;
            }
            if (i == uh2Var.D0) {
                return 35L;
            }
            if (i == uh2Var.R0) {
                return 36L;
            }
            if (i == uh2Var.T0) {
                return 37L;
            }
            if (i == uh2Var.U0) {
                return 38L;
            }
            if (i == uh2Var.V0) {
                return 39L;
            }
            if (i == uh2Var.W0) {
                return 40L;
            }
            if (i == uh2Var.Y0) {
                return 41L;
            }
            if (i == uh2Var.Z0) {
                return 42L;
            }
            if (i == uh2Var.a1) {
                return 43L;
            }
            if (i == uh2Var.d0) {
                return 44L;
            }
            if (i == uh2Var.m0) {
                return 45L;
            }
            if (i == uh2Var.n0) {
                return 46L;
            }
            if (i == uh2Var.o0) {
                return 47L;
            }
            if (i == uh2Var.p0) {
                return 48L;
            }
            if (i == uh2Var.r0) {
                return 49L;
            }
            if (i == uh2Var.e0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        uh2 uh2Var = this.e;
        if (i != uh2Var.L0 && i != uh2Var.N0 && i != uh2Var.M0 && i != uh2Var.F0 && i != uh2Var.G0 && i != uh2Var.I0 && i != uh2Var.H0 && i != uh2Var.K0 && i != uh2Var.J0 && i != uh2Var.n0 && i != uh2Var.T0 && i != uh2Var.U0 && i != uh2Var.V0 && i != uh2Var.Y0 && i != uh2Var.Z0 && i != uh2Var.a1) {
            if (i != uh2Var.D0 && i != uh2Var.R0 && i != uh2Var.W0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != uh2Var.s0 && i != uh2Var.u0 && i != uh2Var.P0 && i != uh2Var.w0) {
                    if (i != 2 && i != uh2Var.y0) {
                        if (i != uh2Var.b0 && i != uh2Var.c0 && i != uh2Var.d0 && i != uh2Var.f0 && i != uh2Var.g0 && i != uh2Var.h0 && i != uh2Var.j0 && i != uh2Var.k0 && i != uh2Var.l0 && i != uh2Var.m0 && i != uh2Var.C0 && i != uh2Var.i0 && i != uh2Var.O0 && i != uh2Var.a0 && i != uh2Var.q0 && i != uh2Var.o0 && i != uh2Var.r0 && i != uh2Var.e0) {
                            if (i == uh2Var.v0 || i == uh2Var.A0 || i == uh2Var.p0) {
                                return 1;
                            }
                            if (i == uh2Var.Q0) {
                                return 6;
                            }
                            if (i == uh2Var.z0) {
                                return 11;
                            }
                            if (i != uh2Var.B0) {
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
    public final void t(defpackage.pp9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th2.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View ifeVar;
        View or5Var;
        int i2;
        int i3;
        krd krdVar;
        Context context = this.c;
        uh2 uh2Var = this.e;
        switch (i) {
            case 0:
                ifeVar = new ife(context, null);
                qsd.h(ord.X5, null, ifeVar);
                break;
            case 1:
                ifeVar = new xod(context);
                break;
            case 2:
            default:
                ifeVar = new fqd(context);
                qsd.h(ord.X5, null, ifeVar);
                break;
            case 3:
                or5Var = new or5(this.c, ord.F6, 21, 15, true, null);
                qsd.h(ord.X5, null, or5Var);
                ifeVar = or5Var;
                break;
            case 4:
            case 9:
                ifeVar = new kod(context);
                qsd.h(ord.X5, null, ifeVar);
                break;
            case 5:
                ifeVar = new iva(context, (de9) null);
                break;
            case 6:
                ifeVar = new rod(null, context, false);
                qsd.h(ord.X5, null, ifeVar);
                break;
            case 7:
                vy8 vy8Var = new vy8(context, 0, null, null);
                qsd.h(ord.X5, null, vy8Var);
                vy8Var.d(new d7(this, (byte) 12));
                ifeVar = vy8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                uh2Var.d = frameLayout;
                int i4 = ord.U6;
                qsd.h(i4, null, frameLayout);
                uh2Var.e = new FrameLayout(context);
                ip ipVar = new ip(context, true, false, false);
                uh2Var.f = ipVar;
                ipVar.setTypeface(an.o());
                uh2Var.f.setTextColor(-1);
                uh2Var.f.setTextSize(an.M(14.0f));
                uh2Var.f.setGravity(17);
                ip ipVar2 = uh2Var.f;
                StringBuilder sb = new StringBuilder(qo6.M0(2131754452, null));
                sb.append(" ");
                if (uh2Var.O) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(qo6.M0(i2, null));
                ipVar2.setText(sb.toString());
                uh2Var.e.addView(uh2Var.f, tzg.e(-2, -2, 17));
                uh2Var.e.setBackground(grd.f(ord.xi, 4.0f));
                uh2Var.e.setOnClickListener(new t91(this, (byte) 16));
                uh2Var.d.addView(uh2Var.e, tzg.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                uh2Var.d.setLayoutParams(new bp9(-1, -2));
                View view = new View(context);
                qsd.h(i4, null, view);
                uh2Var.d.setClipChildren(false);
                uh2Var.d.setClipToPadding(false);
                uh2Var.d.addView(view, tzg.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                ifeVar = uh2Var.d;
                break;
            case 10:
                al2 al2Var = new al2(4, 21, uh2Var.getResourceProvider(), this.c, false);
                al2Var.setPad(1);
                al2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                al2Var.getCheckBoxRound().b(ord.P6, ord.a7, ord.e7);
                al2Var.setEnabled(true);
                qsd.h(ord.X5, null, al2Var);
                ifeVar = al2Var;
                break;
            case 11:
                i3 = ((e) uh2Var).currentAccount;
                krdVar = ((e) uh2Var).resourceProvider;
                or5Var = new gnd(i3, -uh2Var.s, krdVar, this.c);
                ifeVar = or5Var;
                break;
        }
        return new pp9(ifeVar);
    }

    @Override
    public final void y(pp9 pp9Var) {
        int b = pp9Var.b();
        uh2 uh2Var = this.e;
        if (b == uh2Var.y0) {
            uh2Var.z0(pp9Var.a);
        }
    }

    @Override
    public final void z(pp9 pp9Var) {
        int b = pp9Var.b();
        uh2 uh2Var = this.e;
        if (b == uh2Var.z0 && uh2Var.getParentActivity() != null) {
            an.x1(uh2Var.getParentActivity().getCurrentFocus());
        }
    }
}
