package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lf2 extends bh9 {
    public final Context c;
    public boolean d;
    public final mf2 e;

    public lf2(mf2 mf2Var, Context context) {
        this.e = mf2Var;
        if (mf2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        bxb bxbVar;
        int i = ci9Var.f;
        mf2 mf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = mf2Var.T;
        int i2 = mf2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = mf2Var.R;
        if (!mf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !mf2Var.O)) || i != 4 || ci9Var.b() != mf2Var.i0)) {
            if (mf2Var.M) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = ci9Var.b();
                    if (b == mf2Var.a0) {
                        if (!tL_chatAdminRights.add_admins && ((bxbVar = mf2Var.x) == null || !bxbVar.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || mf2Var.O) {
                        if (b == mf2Var.b0) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !mf2Var.I) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == mf2Var.c0) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == mf2Var.d0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == mf2Var.e0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == mf2Var.f0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == mf2Var.g0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == mf2Var.O0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == mf2Var.h0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == mf2Var.i0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == mf2Var.j0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == mf2Var.k0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == mf2Var.l0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == mf2Var.m0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == mf2Var.q0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == mf2Var.Y0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == mf2Var.Z0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == mf2Var.a1) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == mf2Var.r0) {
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
        mf2 mf2Var = this.e;
        if (mf2Var.H == 2) {
            if (i == mf2Var.a0) {
                return 1L;
            }
            if (i == mf2Var.b0) {
                return 2L;
            }
            if (i == mf2Var.c0) {
                return 3L;
            }
            if (i == mf2Var.f0) {
                return 4L;
            }
            if (i == mf2Var.g0) {
                return 5L;
            }
            if (i == mf2Var.h0) {
                return 6L;
            }
            if (i == mf2Var.i0) {
                return 7L;
            }
            if (i == mf2Var.j0) {
                return 8L;
            }
            if (i == mf2Var.k0) {
                return 9L;
            }
            if (i == mf2Var.l0) {
                return 10L;
            }
            if (i == mf2Var.s0) {
                return 11L;
            }
            if (i == mf2Var.t0) {
                return 12L;
            }
            if (i == mf2Var.u0) {
                return 13L;
            }
            if (i == mf2Var.v0) {
                return 14L;
            }
            if (i == mf2Var.w0) {
                return 15L;
            }
            if (i == mf2Var.x0) {
                return 16L;
            }
            if (i == mf2Var.y0) {
                return 17L;
            }
            if (i == mf2Var.z0) {
                return 18L;
            }
            if (i == mf2Var.A0) {
                return 19L;
            }
            if (i == mf2Var.C0) {
                return 20L;
            }
            if (i == mf2Var.F0) {
                return 21L;
            }
            if (i == mf2Var.L0) {
                return 22L;
            }
            if (i == mf2Var.M0) {
                return 23L;
            }
            if (i == mf2Var.N0) {
                return 24L;
            }
            if (i == mf2Var.O0) {
                return 25L;
            }
            if (i == mf2Var.P0) {
                return 26L;
            }
            if (i == mf2Var.Q0) {
                return 27L;
            }
            if (i == mf2Var.B0) {
                return 28L;
            }
            if (i == mf2Var.q0) {
                return 29L;
            }
            if (i == mf2Var.G0) {
                return 30L;
            }
            if (i == mf2Var.I0) {
                return 31L;
            }
            if (i == mf2Var.H0) {
                return 32L;
            }
            if (i == mf2Var.J0) {
                return 33L;
            }
            if (i == mf2Var.K0) {
                return 34L;
            }
            if (i == mf2Var.D0) {
                return 35L;
            }
            if (i == mf2Var.R0) {
                return 36L;
            }
            if (i == mf2Var.T0) {
                return 37L;
            }
            if (i == mf2Var.U0) {
                return 38L;
            }
            if (i == mf2Var.V0) {
                return 39L;
            }
            if (i == mf2Var.W0) {
                return 40L;
            }
            if (i == mf2Var.Y0) {
                return 41L;
            }
            if (i == mf2Var.Z0) {
                return 42L;
            }
            if (i == mf2Var.a1) {
                return 43L;
            }
            if (i == mf2Var.d0) {
                return 44L;
            }
            if (i == mf2Var.m0) {
                return 45L;
            }
            if (i == mf2Var.n0) {
                return 46L;
            }
            if (i == mf2Var.o0) {
                return 47L;
            }
            if (i == mf2Var.p0) {
                return 48L;
            }
            if (i == mf2Var.r0) {
                return 49L;
            }
            if (i == mf2Var.e0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        mf2 mf2Var = this.e;
        if (i != mf2Var.L0 && i != mf2Var.N0 && i != mf2Var.M0 && i != mf2Var.F0 && i != mf2Var.G0 && i != mf2Var.I0 && i != mf2Var.H0 && i != mf2Var.K0 && i != mf2Var.J0 && i != mf2Var.n0 && i != mf2Var.T0 && i != mf2Var.U0 && i != mf2Var.V0 && i != mf2Var.Y0 && i != mf2Var.Z0 && i != mf2Var.a1) {
            if (i != mf2Var.D0 && i != mf2Var.R0 && i != mf2Var.W0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != mf2Var.s0 && i != mf2Var.u0 && i != mf2Var.P0 && i != mf2Var.w0) {
                    if (i != 2 && i != mf2Var.y0) {
                        if (i != mf2Var.b0 && i != mf2Var.c0 && i != mf2Var.d0 && i != mf2Var.f0 && i != mf2Var.g0 && i != mf2Var.h0 && i != mf2Var.j0 && i != mf2Var.k0 && i != mf2Var.l0 && i != mf2Var.m0 && i != mf2Var.C0 && i != mf2Var.i0 && i != mf2Var.O0 && i != mf2Var.a0 && i != mf2Var.q0 && i != mf2Var.o0 && i != mf2Var.r0 && i != mf2Var.e0) {
                            if (i == mf2Var.v0 || i == mf2Var.A0 || i == mf2Var.p0) {
                                return 1;
                            }
                            if (i == mf2Var.Q0) {
                                return 6;
                            }
                            if (i == mf2Var.z0) {
                                return 11;
                            }
                            if (i != mf2Var.B0) {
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
    public final void t(defpackage.ci9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf2.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View p9fVar;
        View bm5Var;
        int i2;
        int i3;
        ule uleVar;
        Context context = this.c;
        mf2 mf2Var = this.e;
        switch (i) {
            case 0:
                p9fVar = new p9f(context, null);
                ane.h(yle.X5, null, p9fVar);
                break;
            case 1:
                p9fVar = new fje(context);
                break;
            case 2:
            default:
                p9fVar = new nke(context);
                ane.h(yle.X5, null, p9fVar);
                break;
            case 3:
                bm5Var = new bm5(this.c, yle.F6, 21, 15, true, null);
                ane.h(yle.X5, null, bm5Var);
                p9fVar = bm5Var;
                break;
            case 4:
            case 9:
                p9fVar = new sie(context);
                ane.h(yle.X5, null, p9fVar);
                break;
            case 5:
                p9fVar = new tma(context, (y69) null);
                break;
            case 6:
                p9fVar = new zie(null, context, false);
                ane.h(yle.X5, null, p9fVar);
                break;
            case 7:
                ds8 ds8Var = new ds8(context, 0, null, null);
                ane.h(yle.X5, null, ds8Var);
                ds8Var.d(new u(this, (byte) 15));
                p9fVar = ds8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                mf2Var.d = frameLayout;
                int i4 = yle.U6;
                ane.h(i4, null, frameLayout);
                mf2Var.e = new FrameLayout(context);
                vo voVar = new vo(context, true, false, false);
                mf2Var.f = voVar;
                voVar.setTypeface(nm.o());
                mf2Var.f.setTextColor(-1);
                mf2Var.f.setTextSize(nm.M(14.0f));
                mf2Var.f.setGravity(17);
                vo voVar2 = mf2Var.f;
                StringBuilder sb = new StringBuilder(fj6.M0(2131754452, null));
                sb.append(" ");
                if (mf2Var.O) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(fj6.M0(i2, null));
                voVar2.setText(sb.toString());
                mf2Var.e.addView(mf2Var.f, euh.e(-2, -2, 17));
                mf2Var.e.setBackground(qle.f(yle.xi, 4.0f));
                mf2Var.e.setOnClickListener(new p81(this, (byte) 16));
                mf2Var.d.addView(mf2Var.e, euh.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                mf2Var.d.setLayoutParams(new oh9(-1, -2));
                View view = new View(context);
                ane.h(i4, null, view);
                mf2Var.d.setClipChildren(false);
                mf2Var.d.setClipToPadding(false);
                mf2Var.d.addView(view, euh.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                p9fVar = mf2Var.d;
                break;
            case 10:
                oi2 oi2Var = new oi2(4, 21, mf2Var.getResourceProvider(), this.c, false);
                oi2Var.setPad(1);
                oi2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                oi2Var.getCheckBoxRound().b(yle.P6, yle.a7, yle.e7);
                oi2Var.setEnabled(true);
                ane.h(yle.X5, null, oi2Var);
                p9fVar = oi2Var;
                break;
            case 11:
                i3 = ((e) mf2Var).currentAccount;
                uleVar = ((e) mf2Var).resourceProvider;
                bm5Var = new phe(i3, -mf2Var.s, uleVar, this.c);
                p9fVar = bm5Var;
                break;
        }
        return new ci9(p9fVar);
    }

    @Override
    public final void y(ci9 ci9Var) {
        int b = ci9Var.b();
        mf2 mf2Var = this.e;
        if (b == mf2Var.y0) {
            mf2Var.z0(ci9Var.a);
        }
    }

    @Override
    public final void z(ci9 ci9Var) {
        int b = ci9Var.b();
        mf2 mf2Var = this.e;
        if (b == mf2Var.z0 && mf2Var.getParentActivity() != null) {
            nm.x1(mf2Var.getParentActivity().getCurrentFocus());
        }
    }
}
