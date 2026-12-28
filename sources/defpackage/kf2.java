package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kf2 extends jf9 {
    public final Context c;
    public boolean d;
    public final lf2 e;

    public kf2(lf2 lf2Var, Context context) {
        this.e = lf2Var;
        if (lf2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        tub tubVar;
        int i = kg9Var.f;
        lf2 lf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = lf2Var.T;
        int i2 = lf2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = lf2Var.R;
        if (!lf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !lf2Var.O)) || i != 4 || kg9Var.b() != lf2Var.i0)) {
            if (lf2Var.M) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = kg9Var.b();
                    if (b == lf2Var.a0) {
                        if (!tL_chatAdminRights.add_admins && ((tubVar = lf2Var.x) == null || !tubVar.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || lf2Var.O) {
                        if (b == lf2Var.b0) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !lf2Var.I) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == lf2Var.c0) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == lf2Var.d0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == lf2Var.e0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == lf2Var.f0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == lf2Var.g0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == lf2Var.O0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == lf2Var.h0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == lf2Var.i0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == lf2Var.j0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == lf2Var.k0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == lf2Var.l0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == lf2Var.m0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == lf2Var.q0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == lf2Var.Y0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == lf2Var.Z0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == lf2Var.a1) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == lf2Var.r0) {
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
        lf2 lf2Var = this.e;
        if (lf2Var.H == 2) {
            if (i == lf2Var.a0) {
                return 1L;
            }
            if (i == lf2Var.b0) {
                return 2L;
            }
            if (i == lf2Var.c0) {
                return 3L;
            }
            if (i == lf2Var.f0) {
                return 4L;
            }
            if (i == lf2Var.g0) {
                return 5L;
            }
            if (i == lf2Var.h0) {
                return 6L;
            }
            if (i == lf2Var.i0) {
                return 7L;
            }
            if (i == lf2Var.j0) {
                return 8L;
            }
            if (i == lf2Var.k0) {
                return 9L;
            }
            if (i == lf2Var.l0) {
                return 10L;
            }
            if (i == lf2Var.s0) {
                return 11L;
            }
            if (i == lf2Var.t0) {
                return 12L;
            }
            if (i == lf2Var.u0) {
                return 13L;
            }
            if (i == lf2Var.v0) {
                return 14L;
            }
            if (i == lf2Var.w0) {
                return 15L;
            }
            if (i == lf2Var.x0) {
                return 16L;
            }
            if (i == lf2Var.y0) {
                return 17L;
            }
            if (i == lf2Var.z0) {
                return 18L;
            }
            if (i == lf2Var.A0) {
                return 19L;
            }
            if (i == lf2Var.C0) {
                return 20L;
            }
            if (i == lf2Var.F0) {
                return 21L;
            }
            if (i == lf2Var.L0) {
                return 22L;
            }
            if (i == lf2Var.M0) {
                return 23L;
            }
            if (i == lf2Var.N0) {
                return 24L;
            }
            if (i == lf2Var.O0) {
                return 25L;
            }
            if (i == lf2Var.P0) {
                return 26L;
            }
            if (i == lf2Var.Q0) {
                return 27L;
            }
            if (i == lf2Var.B0) {
                return 28L;
            }
            if (i == lf2Var.q0) {
                return 29L;
            }
            if (i == lf2Var.G0) {
                return 30L;
            }
            if (i == lf2Var.I0) {
                return 31L;
            }
            if (i == lf2Var.H0) {
                return 32L;
            }
            if (i == lf2Var.J0) {
                return 33L;
            }
            if (i == lf2Var.K0) {
                return 34L;
            }
            if (i == lf2Var.D0) {
                return 35L;
            }
            if (i == lf2Var.R0) {
                return 36L;
            }
            if (i == lf2Var.T0) {
                return 37L;
            }
            if (i == lf2Var.U0) {
                return 38L;
            }
            if (i == lf2Var.V0) {
                return 39L;
            }
            if (i == lf2Var.W0) {
                return 40L;
            }
            if (i == lf2Var.Y0) {
                return 41L;
            }
            if (i == lf2Var.Z0) {
                return 42L;
            }
            if (i == lf2Var.a1) {
                return 43L;
            }
            if (i == lf2Var.d0) {
                return 44L;
            }
            if (i == lf2Var.m0) {
                return 45L;
            }
            if (i == lf2Var.n0) {
                return 46L;
            }
            if (i == lf2Var.o0) {
                return 47L;
            }
            if (i == lf2Var.p0) {
                return 48L;
            }
            if (i == lf2Var.r0) {
                return 49L;
            }
            if (i == lf2Var.e0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        lf2 lf2Var = this.e;
        if (i != lf2Var.L0 && i != lf2Var.N0 && i != lf2Var.M0 && i != lf2Var.F0 && i != lf2Var.G0 && i != lf2Var.I0 && i != lf2Var.H0 && i != lf2Var.K0 && i != lf2Var.J0 && i != lf2Var.n0 && i != lf2Var.T0 && i != lf2Var.U0 && i != lf2Var.V0 && i != lf2Var.Y0 && i != lf2Var.Z0 && i != lf2Var.a1) {
            if (i != lf2Var.D0 && i != lf2Var.R0 && i != lf2Var.W0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != lf2Var.s0 && i != lf2Var.u0 && i != lf2Var.P0 && i != lf2Var.w0) {
                    if (i != 2 && i != lf2Var.y0) {
                        if (i != lf2Var.b0 && i != lf2Var.c0 && i != lf2Var.d0 && i != lf2Var.f0 && i != lf2Var.g0 && i != lf2Var.h0 && i != lf2Var.j0 && i != lf2Var.k0 && i != lf2Var.l0 && i != lf2Var.m0 && i != lf2Var.C0 && i != lf2Var.i0 && i != lf2Var.O0 && i != lf2Var.a0 && i != lf2Var.q0 && i != lf2Var.o0 && i != lf2Var.r0 && i != lf2Var.e0) {
                            if (i == lf2Var.v0 || i == lf2Var.A0 || i == lf2Var.p0) {
                                return 1;
                            }
                            if (i == lf2Var.Q0) {
                                return 6;
                            }
                            if (i == lf2Var.z0) {
                                return 11;
                            }
                            if (i != lf2Var.B0) {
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
    public final void t(defpackage.kg9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf2.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View x5fVar;
        View zl5Var;
        int i2;
        int i3;
        wie wieVar;
        Context context = this.c;
        lf2 lf2Var = this.e;
        switch (i) {
            case 0:
                x5fVar = new x5f(context, null);
                cke.h(aje.X5, null, x5fVar);
                break;
            case 1:
                x5fVar = new jge(context);
                break;
            case 2:
            default:
                x5fVar = new rhe(context);
                cke.h(aje.X5, null, x5fVar);
                break;
            case 3:
                zl5Var = new zl5(this.c, aje.F6, 21, 15, true, null);
                cke.h(aje.X5, null, zl5Var);
                x5fVar = zl5Var;
                break;
            case 4:
            case 9:
                x5fVar = new wfe(context);
                cke.h(aje.X5, null, x5fVar);
                break;
            case 5:
                x5fVar = new yka(context, (g59) null);
                break;
            case 6:
                x5fVar = new dge(null, context, false);
                cke.h(aje.X5, null, x5fVar);
                break;
            case 7:
                lq8 lq8Var = new lq8(context, 0, null, null);
                cke.h(aje.X5, null, lq8Var);
                lq8Var.d(new u(this, (byte) 15));
                x5fVar = lq8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                lf2Var.d = frameLayout;
                int i4 = aje.U6;
                cke.h(i4, null, frameLayout);
                lf2Var.e = new FrameLayout(context);
                vo voVar = new vo(context, true, false, false);
                lf2Var.f = voVar;
                voVar.setTypeface(nm.o());
                lf2Var.f.setTextColor(-1);
                lf2Var.f.setTextSize(nm.M(14.0f));
                lf2Var.f.setGravity(17);
                vo voVar2 = lf2Var.f;
                StringBuilder sb = new StringBuilder(ki6.M0(2131754452, null));
                sb.append(" ");
                if (lf2Var.O) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(ki6.M0(i2, null));
                voVar2.setText(sb.toString());
                lf2Var.e.addView(lf2Var.f, nqh.e(-2, -2, 17));
                lf2Var.e.setBackground(sie.f(aje.xi, 4.0f));
                lf2Var.e.setOnClickListener(new o81(this, (byte) 16));
                lf2Var.d.addView(lf2Var.e, nqh.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                lf2Var.d.setLayoutParams(new wf9(-1, -2));
                View view = new View(context);
                cke.h(i4, null, view);
                lf2Var.d.setClipChildren(false);
                lf2Var.d.setClipToPadding(false);
                lf2Var.d.addView(view, nqh.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                x5fVar = lf2Var.d;
                break;
            case 10:
                ni2 ni2Var = new ni2(4, 21, lf2Var.getResourceProvider(), this.c, false);
                ni2Var.setPad(1);
                ni2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ni2Var.getCheckBoxRound().b(aje.P6, aje.a7, aje.e7);
                ni2Var.setEnabled(true);
                cke.h(aje.X5, null, ni2Var);
                x5fVar = ni2Var;
                break;
            case 11:
                i3 = ((e) lf2Var).currentAccount;
                wieVar = ((e) lf2Var).resourceProvider;
                zl5Var = new tee(i3, -lf2Var.s, wieVar, this.c);
                x5fVar = zl5Var;
                break;
        }
        return new kg9(x5fVar);
    }

    @Override
    public final void y(kg9 kg9Var) {
        int b = kg9Var.b();
        lf2 lf2Var = this.e;
        if (b == lf2Var.y0) {
            lf2Var.z0(kg9Var.a);
        }
    }

    @Override
    public final void z(kg9 kg9Var) {
        int b = kg9Var.b();
        lf2 lf2Var = this.e;
        if (b == lf2Var.z0 && lf2Var.getParentActivity() != null) {
            nm.x1(lf2Var.getParentActivity().getCurrentFocus());
        }
    }
}
